document.addEventListener("DOMContentLoaded", () => {
  const inputFiltro = document.getElementById("filtroTabela");
  const tabela = document.getElementById("tabelaAvaliacoes");
  const linhas = tabela.getElementsByTagName("tbody")[0].getElementsByTagName("tr");

  inputFiltro.addEventListener("input", () => {
    const termo = inputFiltro.value.toLowerCase();

    for (let i = 0; i < linhas.length; i++) {
      const nomeConteudo = linhas[i].getElementsByTagName("td")[0].textContent.toLowerCase();

      if (nomeConteudo.includes(termo)) {
        linhas[i].style.display = ""; // mostrar linha
      } else {
        linhas[i].style.display = "none"; // esconder linha
      }
    }
  });
});