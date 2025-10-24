/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.controller;

import com.streaming.servicoStreaming.model.Administrador;
import com.streaming.servicoStreaming.model.Moderador;
import com.streaming.servicoStreaming.model.Sugestao;
import com.streaming.servicoStreaming.model.Usuario;
import com.streaming.servicoStreaming.service.SugestaoService;
import com.streaming.servicoStreaming.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Duwann
 */

@Controller
public class HomeController {
    
    @Autowired
    private SugestaoService sugestaoService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    
    public HomeController(SugestaoService sugestaoService) {
        this.sugestaoService = sugestaoService;
    }
    
// Página inicial
    @GetMapping({"/", "/home"})
    public String home(Model model, HttpSession session) {
        model.addAttribute("titulo", "Serviço de Streaming");
        model.addAttribute("sugestoes", sugestaoService.listarTodos());
        model.addAttribute("paginaAtual", "home");

        // Sessões separadas
        model.addAttribute("usuarioLogado", usuarioService.usuarioLogado(session));
        model.addAttribute("adminLogado", usuarioService.adminLogado(session));
        model.addAttribute("moderadorLogado", usuarioService.moderadorLogado(session));

        return "home"; // Renderiza home.html
    }

    // Salvar sugestão
    @PostMapping("/sugestoes")
public String salvarSugestao(@RequestParam("sugestao") String descricao,
                                 HttpSession session,
                                 RedirectAttributes redirectAttrs) {

        Usuario usuario = usuarioService.usuarioLogado(session);
        Administrador admin = usuarioService.adminLogado(session);
        Moderador moderador = usuarioService.moderadorLogado(session);

        if (usuario == null && admin == null && moderador == null) {
            redirectAttrs.addFlashAttribute("mensagem", "⚠️ Você precisa estar logado para enviar uma sugestão!");
            return "redirect:/home";
        }

        if (descricao == null || descricao.trim().isEmpty()) {
            redirectAttrs.addFlashAttribute("mensagem", "⚠️ O campo de sugestão não pode estar vazio!");
            return "redirect:/home";
        }

        Sugestao s = new Sugestao();
        s.setDescricao(descricao);
        s.setDataHora(LocalDateTime.now());

        if (usuario != null) {
            s.setNome(usuario.getNome());
            s.setUsuario(usuario);
        } else if (admin != null) {
            s.setNome(admin.getNome());
        } else {
            s.setNome(moderador.getNome());
        }

        sugestaoService.salvar(s);
        redirectAttrs.addFlashAttribute("mensagem", "✅ Sugestão enviada com sucesso!");
        return "redirect:/home";
    }
}