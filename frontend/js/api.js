async function apiRequest(path, options = {}) {
  const response = await fetch(`${window.APRAVA_CONFIG.API_BASE_URL}${path}`, {
    ...options,
    headers: { "Content-Type": "application/json", ...(options.headers || {}) }
  });
  const data = response.status === 204 ? null : await response.json().catch(() => ({}));
  if (!response.ok) throw new Error(data?.error || data?.message || "Request failed. Please try again.");
  return data;
}
async function loadProducts() {
  const target = document.querySelector("[data-products]");
  if (!target) return;
  try {
    const products = await apiRequest("/products");
    target.innerHTML = products.length ? products.map(p => `
      <article class="card product-card">
        ${p.imageUrl ? `<img src="${escapeHtml(p.imageUrl)}" alt="${escapeHtml(p.name)}" loading="lazy">` : ""}
        <span class="pill">${escapeHtml(p.category)}</span>
        <h3>${escapeHtml(p.name)}</h3><p>${escapeHtml(p.description || "")}</p>
        <a class="text-link" href="quote.html">Request details →</a>
      </article>`).join("") : "<p>No products are currently listed. Contact us for sourcing requirements.</p>";
  } catch { target.innerHTML = "<p>Product catalogue is temporarily unavailable. Please contact us.</p>"; }
}
function escapeHtml(value) {
  return String(value ?? "").replace(/[&<>"']/g, c => ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));
}
document.addEventListener("DOMContentLoaded", loadProducts);
