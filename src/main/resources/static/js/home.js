document.addEventListener("DOMContentLoaded", function () {
  const form = document.getElementById("formSugestao");
  const msg = document.getElementById("mensagem");

  form.addEventListener("submit", async function (e) {
    e.preventDefault();

    const sugestao = form.sugestao.value.trim();

    if (!sugestao) {
      msg.innerHTML = `
        <div class="alert alert-warning alert-dismissible fade show" role="alert">
          ⚠️ O campo de sugestão não pode estar vazio!
          <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
      `;
      return;
    }

    try {
      const resp = await fetch(form.action, {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: `sugestao=${encodeURIComponent(sugestao)}`
      });

      if (resp.redirected) {
        window.location.href = resp.url;
      } else {
        msg.innerHTML = `
          <div class="alert alert-warning alert-dismissible fade show" role="alert">
            ⚠️ Erro ao enviar a sugestão.
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
          </div>
        `;
      }
    } catch (err) {
      msg.innerHTML = `
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
          ❌ Erro de conexão com o servidor.
          <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
      `;
    }
  });
});
