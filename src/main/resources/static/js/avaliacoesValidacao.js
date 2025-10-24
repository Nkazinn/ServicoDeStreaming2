document.addEventListener("DOMContentLoaded", function () {

  const formAvaliacao = document.getElementById("formAvaliacao");
  const msgDiv = document.getElementById("mensagem");

  // Validação simples do campo nota
  formAvaliacao.addEventListener("submit", function (e) {
    const nota = parseInt(formAvaliacao.nota.value);
    if (isNaN(nota) || nota < 1 || nota > 5) {
      e.preventDefault(); // impede envio
      if (msgDiv) {
        msgDiv.innerHTML = `
          <div class="alert alert-warning alert-dismissible fade show" role="alert">
            ⚠️ Informe uma nota válida entre 1 e 5.
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
          </div>`;
      }
    }
  });

  // Fechar alertas automaticamente após 5 segundos
  const alerts = document.querySelectorAll(".alert");
  alerts.forEach(alert => {
    setTimeout(() => {
      alert.classList.remove("show");
      alert.classList.add("hide");
    }, 5000);
  });

});