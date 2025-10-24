document.addEventListener("DOMContentLoaded", () => {
  const resultadoDiv = document.getElementById("resultado");
  const inputPesquisa = document.getElementById("pesquisa");
  const msg = document.getElementById("mensagem");

  async function carregarConteudos() {
    try {
      const resp = await fetch("/api/Conteudo");
      if (!resp.ok) throw new Error("Falha ao carregar conteúdos");

      const dados = await resp.json();

      if (!Array.isArray(dados) || dados.length === 0) {
        resultadoDiv.innerHTML = "<p>Nenhum item cadastrado.</p>";
        return;
      }

      exibirConteudos(dados);
    } catch (err) {
      console.error(err);
      resultadoDiv.innerHTML = "<p class='text-danger'>Erro ao carregar conteúdos.</p>";
      if (msg) {
        msg.innerHTML = `
          <div class="alert alert-danger alert-dismissible fade show" role="alert">
            ❌ Erro de conexão com o servidor.
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
          </div>
        `;
      }
    }
  }

  function exibirConteudos(lista) {
    if (lista.length === 0) {
      resultadoDiv.innerHTML = "<p>Nenhum item encontrado.</p>";
      return;
    }

    resultadoDiv.innerHTML = lista
      .map(
        (item) => `
        <div class="card mb-3 text-dark shadow-sm">
          <div class="card-body">
            <h5 class="card-title">${item.titulo}</h5>
            <p><strong>Tipo:</strong> ${item.tipoConteudo}</p>
            <p><strong>Episódios/Partes:</strong> ${item.quantiEpisodio}</p>
            <p><strong>Lançamento:</strong> ${item.dataLancamento}</p>
            <p><strong>Autor:</strong> ${item.autor}</p>
            <p><strong>Descrição:</strong> ${item.descricao}</p>
            <p><strong>URL:</strong> <a href="${item.url}" target="_blank">${item.url}</a></p>
          </div>
        </div>
      `
      )
      .join("");
  }

  inputPesquisa.addEventListener("input", async () => {
    const termo = inputPesquisa.value.toLowerCase();

    try {
      const resp = await fetch("/api/Conteudo");
      const dados = await resp.json();

      const filtrado = dados.filter((item) =>
        item.titulo.toLowerCase().includes(termo)
      );

      exibirConteudos(filtrado);
    } catch (err) {
      console.error(err);
    }
  });

  carregarConteudos();
});
