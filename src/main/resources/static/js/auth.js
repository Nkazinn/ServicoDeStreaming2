/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

document.addEventListener("DOMContentLoaded", () => {
  const usuarioArea = document.getElementById("usuarioArea");

  // Captura dados inseridos pelo Thymeleaf via atributos data-*
  const nome = usuarioArea?.dataset.nome;
  const tipo = usuarioArea?.dataset.tipo;

  if (nome && tipo) {
    // Exibe nome + dropdown
    usuarioArea.innerHTML = `
      <div class="dropdown">
        <a class="btn btn-secondary dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
          👤 ${nome}
        </a>
        <ul class="dropdown-menu dropdown-menu-end">
          <li><span class="dropdown-item-text">${tipo}</span></li>
          <li><hr class="dropdown-divider"></li>
          <li><a class="dropdown-item" href="#" id="logoutBtn">Sair</a></li>
        </ul>
      </div>
    `;

    // Logout → redireciona para o endpoint do backend
    document.getElementById("logoutBtn").addEventListener("click", (e) => {
      e.preventDefault();
      window.location.href = "/logout";
    });

  } else {
    // Nenhum logado → mostra botão de login
    usuarioArea.innerHTML = `<a href="/login" class="btn btn-outline-primary text-white">Login</a>`;
  }
});