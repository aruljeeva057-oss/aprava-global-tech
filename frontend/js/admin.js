
const API = window.APRAVA_CONFIG.API_BASE_URL;

// Get saved admin token
function token() {
  return sessionStorage.getItem("aprava_admin_token");
}

// Common API request for admin operations
async function adminApi(path, options = {}) {
  const res = await fetch(API + path, {
    ...options,
    headers: {
      "Content-Type": "application/json",
      "Authorization": "Bearer " + token(),
      ...(options.headers || {})
    }
  });

  const data = res.status === 204
    ? null
    : await res.json().catch(() => ({}));

  if (res.status === 401 || res.status === 403) {
    sessionStorage.removeItem("aprava_admin_token");

    if (!location.pathname.endsWith("/login.html")) {
      location.href = "login.html";
    }

    throw new Error("Authentication failed. Please log in again.");
  }

  if (!res.ok) {
    throw new Error(
      data?.error || data?.message || "Request failed."
    );
  }

  return data;
}

// Run after page loads
document.addEventListener("DOMContentLoaded", () => {

  // ADMIN LOGIN
  const login = document.querySelector("#admin-login");

  if (login) {
    login.addEventListener("submit", async (e) => {
      e.preventDefault();

      const msg = document.querySelector("#login-message");
      msg.textContent = "Signing in...";

      try {
        const d = await apiRequest("/auth/login", {
          method: "POST",
          body: JSON.stringify({
            email: login.elements.email.value.trim(),
            password: login.elements.password.value
          })
        });

        if (!d.token) {
          throw new Error("Login response did not contain a token.");
        }

        sessionStorage.setItem("aprava_admin_token", d.token);

        location.href = "dashboard.html";

      } catch (err) {
        msg.textContent = err.message;
      }
    });
  }

  // Protect admin pages
  if (document.body.dataset.adminPage && !token()) {
    location.href = "login.html";
    return;
  }

  // LOGOUT
  const logout = document.querySelector("#logout");

  if (logout) {
    logout.addEventListener("click", () => {
      sessionStorage.removeItem("aprava_admin_token");
      location.href = "login.html";
    });
  }

  // DASHBOARD
  if (document.body.dataset.adminPage === "dashboard") {
    loadDashboard();
  }

  // ENQUIRIES
  if (document.body.dataset.adminPage === "enquiries") {
    loadTable(
      "/admin/enquiries",
      "enquiries-table",
      ["id", "name", "email", "service", "status", "createdAt"]
    );
  }

  // QUOTES
  if (document.body.dataset.adminPage === "quotes") {
    loadTable(
      "/admin/quotes",
      "quotes-table",
      ["id", "name", "email", "product", "quantity", "status", "createdAt"]
    );
  }

  // PRODUCTS
  if (document.body.dataset.adminPage === "products") {
    loadProductsAdmin();
  }

  // SERVICES
  if (document.body.dataset.adminPage === "services") {
    loadServicesAdmin();
  }
});

// LOAD DASHBOARD STATISTICS
async function loadDashboard() {
  try {
    const d = await adminApi("/admin/dashboard");

    Object.entries(d).forEach(([key, value]) => {
      const el = document.querySelector(`[data-stat="${key}"]`);

      if (el) {
        el.textContent = value;
      }
    });

  } catch (err) {
    console.error("Dashboard error:", err);

    const main = document.querySelector("main");

    if (main) {
      const message = document.createElement("p");
      message.textContent = "Unable to load dashboard: " + err.message;
      main.appendChild(message);
    }
  }
}

// LOAD ENQUIRIES AND QUOTES
async function loadTable(path, id, cols) {
  const el = document.getElementById(id);

  if (!el) return;

  try {
    const rows = await adminApi(path);

    if (!rows.length) {
      el.innerHTML = "<tr><td colspan='10'>No records found.</td></tr>";
      return;
    }

    el.innerHTML = rows.map(r => `
      <tr>
        ${cols.map(c =>
          `<td>${escapeHtml(r[c] ?? "")}</td>`
        ).join("")}

        <td>
          <select data-status="${r.id}">
            <option value="NEW">NEW</option>
            <option value="IN_PROGRESS">IN_PROGRESS</option>
            <option value="CONTACTED">CONTACTED</option>
            <option value="COMPLETED">COMPLETED</option>
            <option value="CLOSED">CLOSED</option>
          </select>

          <button data-update="${r.id}">Update</button>
        </td>
      </tr>
    `).join("");

    el.querySelectorAll("[data-update]").forEach(button => {
      button.onclick = async () => {
        const id = button.dataset.update;

        const status = el.querySelector(
          `[data-status="${id}"]`
        ).value;

        try {
          await adminApi(`${path}/${id}`, {
            method: "PATCH",
            body: JSON.stringify({ status })
          });

          alert("Status updated successfully.");

        } catch (err) {
          alert(err.message);
        }
      };
    });

  } catch (err) {
    el.innerHTML = `
      <tr>
        <td>${escapeHtml(err.message)}</td>
      </tr>
    `;
  }
}

// LOAD PRODUCTS
async function loadProductsAdmin() {
  const el = document.getElementById("products-table");

  if (!el) return;

  try {
    const rows = await adminApi("/admin/products");

    el.innerHTML = rows.map(p => `
      <tr>
        <td>${p.id}</td>
        <td>${escapeHtml(p.name)}</td>
        <td>${escapeHtml(p.category)}</td>
        <td>${p.active}</td>
        <td>
          <button data-delete="${p.id}">Delete</button>
        </td>
      </tr>
    `).join("");

    el.querySelectorAll("[data-delete]").forEach(button => {
      button.onclick = async () => {
        if (!confirm("Delete this product?")) return;

        try {
          await adminApi(
            "/admin/products/" + button.dataset.delete,
            { method: "DELETE" }
          );

          loadProductsAdmin();

        } catch (err) {
          alert(err.message);
        }
      };
    });

  } catch (err) {
    el.textContent = err.message;
  }
}

// LOAD SERVICES
async function loadServicesAdmin() {
  const el = document.getElementById("services-table");

  if (!el) return;

  try {
    const rows = await adminApi("/admin/services");

    el.innerHTML = rows.map(s => `
      <tr>
        <td>${s.id}</td>
        <td>${escapeHtml(s.name)}</td>
        <td>${escapeHtml(s.category)}</td>
        <td>${s.active}</td>
      </tr>
    `).join("");

  } catch (err) {
    el.innerHTML = `
      <tr>
        <td>${escapeHtml(err.message)}</td>
      </tr>
    `;
  }
}

// HTML SECURITY HELPER
function escapeHtml(value) {
  return String(value ?? "").replace(/[&<>"']/g, c => ({
    "&": "&amp;",
    "<": "&lt;",
    ">": "&gt;",
    '"': "&quot;",
    "'": "&#39;"
  }[c]));
}
