document.addEventListener("DOMContentLoaded", () => {
  document.querySelectorAll("form[data-api]").forEach(form => {
    form.addEventListener("submit", async event => {
      event.preventDefault();
      const notice = form.querySelector(".notice");
      const button = form.querySelector('button[type="submit"]');
      notice.className = "notice"; notice.textContent = "";
      button.disabled = true; button.textContent = "Sending...";
      const payload = Object.fromEntries(new FormData(form).entries());
      try {
        const result = await apiRequest(form.dataset.api, {method:"POST", body:JSON.stringify(payload)});
        notice.className = "notice success"; notice.textContent = result.message || "Submitted successfully.";
        form.reset();
      } catch (error) {
        notice.className = "notice error"; notice.textContent = error.message;
      } finally {
        button.disabled = false; button.textContent = form.dataset.buttonText || "Submit";
      }
    });
  });
});
