/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.controller;

import com.streaming.servicoStreaming.model.Usuario;
import com.streaming.servicoStreaming.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Duwann
 */


@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;

    
    //Lista todos os usuários (pode ser restrita a admin/moderador)
    @GetMapping("/listar")
    public String listarUsuarios(Model model, HttpSession session) {
        Usuario usuarioLogado = usuarioService.usuarioLogado(session);
        if (usuarioLogado == null || 
           (!"admin".equals(usuarioLogado.getTipo()) && !"moderador".equals(usuarioLogado.getTipo()))) {
            return "redirect:/login"; // bloqueia acesso se não for admin/moderador
        }

        List<Usuario> usuarios = usuarioService.listarTodos();
        model.addAttribute("usuarios", usuarios);
        return "usuarios/lista";
    }

    //Formulário de cadastro
    @GetMapping("/novo")
    public String usuarioForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "cadastro"; // arquivo cadastro.html
    }

    //Salvar novo usuário
    @PostMapping("/salvar")
    public String salvarUsuario(Usuario usuario, RedirectAttributes ra) {
        usuarioService.salvar(usuario);
        ra.addFlashAttribute("mensagem", "Usuário cadastrado com sucesso!");
        return "redirect:/usuarios/novo"; 
    }

    //Deletar usuário (somente admin)
    @PostMapping("/{id}/deletar")
    public String deletarUsuario(@PathVariable Integer id, RedirectAttributes ra, HttpSession session) {
        Usuario usuarioLogado = usuarioService.usuarioLogado(session);
        if (usuarioLogado == null || !"admin".equals(usuarioLogado.getTipo())) {
            ra.addFlashAttribute("mensagem", "Acesso negado!");
            return "redirect:/home";
        }

        usuarioService.deletar(id);
        ra.addFlashAttribute("mensagem", "Usuário removido com sucesso!");
        return "redirect:/usuarios/listar";
    }
}
