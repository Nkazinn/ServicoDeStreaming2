/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


document.addEventListener("DOMContentLoaded", function () {
  const formLogin = document.getElementById("formLogin");
  const msg = document.getElementById("mensagem");

  formLogin.addEventListener("submit", async function (e) {
    e.preventDefault();

    const email = formLogin.email.value.trim();
    const senha = formLogin.senha.value.trim();

    // Validação front-end
    if (!email || !senha) {
      msg.innerHTML = `
        <div class="alert alert-warning alert-dismissible fade show" role="alert">
          ⚠️ Preencha todos os campos!
          <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
      `;
      return;
    }

    try {
      // Envia POST para o LoginController
      const resp = await fetch(formLogin.action, {
        method: "POST",
        headers: {
          "Content-Type": "application/x-www-form-urlencoded",
        },
        body: `email=${encodeURIComponent(email)}&senha=${encodeURIComponent(senha)}`,
      });

      if (resp.redirected) {
        // Login bem-sucedido, o Spring redireciona para /home
        window.location.href = resp.url;
      } else {
        // Login falhou
        msg.innerHTML = `
          <div class="alert alert-warning alert-dismissible fade show" role="alert">
            ⚠️ E-mail ou senha incorretos!
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
          </div>
        `;
      }
    } catch (err) {
      console.error("Erro:", err);
      msg.innerHTML = `
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
          ❌ Erro de conexão com servidor.
          <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
      `;
    }
  });
});