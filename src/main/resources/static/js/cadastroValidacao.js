$(document).ready(function () {
  $("#formCadastro").validate({
    rules: {
      nome: {
        required: true,
        minlength: 3
      },
      email: {
        required: true,
        email: true
      },
      senha: {
        required: true,
        minlength: 6
      },
      confirmarSenha: {
        required: true,
        equalTo: "#senha"
      }
    },
    messages: {
      nome: {
        required: "Informe seu nome",
        minlength: "O nome deve ter pelo menos 3 caracteres"
      },
      email: {
        required: "Informe um e-mail",
        email: "Digite um e-mail válido"
      },
      senha: {
        required: "Informe uma senha",
        minlength: "A senha deve ter pelo menos 6 caracteres"
      },
      confirmarSenha: {
        required: "Confirme sua senha",
        equalTo: "As senhas não coincidem"
      }
    },
    errorClass: "text-danger small",

    // coloca o erro **fora do input-group**
    errorPlacement: function (error, element) {
    if (element.parent('.input-group').length) {
      // coloca o erro dentro do input-group, mas abaixo do input
      error.addClass('w-100'); 
      element.parent('.input-group').append(error);
    } else {
      error.insertAfter(element);
    }
  }
  });
});