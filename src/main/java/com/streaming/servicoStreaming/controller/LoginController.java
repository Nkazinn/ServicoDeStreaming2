/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.controller;

import com.streaming.servicoStreaming.model.Administrador;
import com.streaming.servicoStreaming.model.Moderador;
import com.streaming.servicoStreaming.model.Usuario;
import com.streaming.servicoStreaming.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Duwann
 */


@Controller
public class LoginController {
    
    @Autowired
    private UsuarioService usuarioService;

    
    @GetMapping("/login")
    public String loginPage(Model model, HttpSession session) {
        // Evita re-login se já houver usuário logado
        if (session.getAttribute("usuarioLogado") != null ||
            session.getAttribute("adminLogado") != null ||
            session.getAttribute("moderadorLogado") != null) {
            return "redirect:/home";
        }
        return "login";
    }

    @PostMapping("/login")
    public String realizarLogin(
            @RequestParam String email,
            @RequestParam String senha,
            Model model,
            HttpSession session) {

        Object usuario = usuarioService.autenticar(email, senha);

        if (usuario != null) {
            // Limpa possíveis sessões antigas
            session.removeAttribute("usuarioLogado");
            session.removeAttribute("adminLogado");
            session.removeAttribute("moderadorLogado");

            // Define a sessão correta
            if (usuario instanceof Administrador admin) {
                session.setAttribute("adminLogado", admin);
                session.setAttribute("tipoUsuario", "admin");
            } else if (usuario instanceof Moderador mod) {
                session.setAttribute("moderadorLogado", mod);
                session.setAttribute("tipoUsuario", "moderador");
            } else if (usuario instanceof Usuario user) {
                session.setAttribute("usuarioLogado", user);
                session.setAttribute("tipoUsuario", "usuario");
            }

            return "redirect:/home";
        }

        model.addAttribute("mensagem", "⚠️ E-mail ou senha incorretos!");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
