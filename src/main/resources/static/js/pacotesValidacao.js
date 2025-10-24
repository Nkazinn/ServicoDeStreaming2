$(document).ready(function () {
  
  // Máscara para CPF -> 000.000.000-00
  $("#cpf").mask("000.000.000-00");

  // Máscara para telefone -> (00) 00000-0000
  $("#telefone").mask("(00) 00000-0000");

  // Se quiser cartão também -> 0000 0000 0000 0000
  $("#cartao").mask("0000 0000 0000 0000");

  // Para validade -> 00/00 (MM/AA)
  $("#validade").mask("00/00");

  // Para código de segurança -> até 4 dígitos
  $("#codigo").mask("0000");  

  $("#formPacote").validate({
    rules: {
      pacote: {
        required: true
      },
      pagamento: {
        required: true
      },
      cartao: {
        required: true,
        minlength: 13,
        maxlength: 19
      },
      validade: {
        required: true,
        minlength: 5 // MM/AA
      },
      codigo: {
        required: true,
        minlength: 3,
        maxlength: 4,
        number: true
      },
      nome: {
        required: true,
        minlength: 5
      },
      cpf: {
        required: true,
        minlength: 11,
        maxlength: 14
      },
      telefone: {
        required: true,
        minlength: 8
      },
      nascimento: {
        required: true,
        date: true
      }
    },
    messages: {
      pacote: { required: "⚠️ Selecione um pacote." },
      pagamento: { required: "⚠️ Escolha uma forma de pagamento." },
      cartao: {
        required: "⚠️ Informe o número do cartão.",
        minlength: "Cartão inválido.",
        maxlength: "Cartão inválido.",
        number: "Digite apenas números."
      },
      validade: {
        required: "⚠️ Informe a validade.",
        minlength: "Use o formato MM/AA."
      },
      codigo: {
        required: "⚠️ Informe o código de segurança.",
        minlength: "Código inválido.",
        maxlength: "Código inválido.",
        number: "Digite apenas números."
      },
      nome: {
        required: "⚠️ Informe o nome completo.",
        minlength: "Digite o nome completo."
      },
      cpf: {
        required: "⚠️ Informe o CPF.",
        minlength: "CPF inválido.",
        maxlength: "CPF inválido."
      },
      telefone: {
        required: "⚠️ Informe o telefone.",
        minlength: "Número inválido."
      },
      nascimento: { required: "⚠️ Informe a data de nascimento." }
    },
    errorClass: "text-danger small"
  });
});


document.addEventListener("DOMContentLoaded", function () {

  const formAvaliacao = document.getElementById("formPacote");
  const msgDiv = document.getElementById("mensagem");


  // Fechar alertas automaticamente após 5 segundos
  const alerts = document.querySelectorAll(".alert");
  alerts.forEach(alert => {
    setTimeout(() => {
      alert.classList.remove("show");
      alert.classList.add("hide");
    }, 5000);
  });

});