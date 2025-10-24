/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.controller;

import com.streaming.servicoStreaming.model.Avaliacao;
import com.streaming.servicoStreaming.model.Conteudo;
import com.streaming.servicoStreaming.model.abstracts.AvaliacaoMediaDTO;
import com.streaming.servicoStreaming.repository.AvaliacaoRepository;
import com.streaming.servicoStreaming.repository.ConteudoRepository;
import com.streaming.servicoStreaming.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Duwann
 */

@Controller
public class ConteudoController {
    
    @Autowired
    private ConteudoRepository conteudoRepository;
    
    @Autowired
    private AvaliacaoRepository avaliacaoRepository;
   
    @Autowired
    private UsuarioService usuarioService;
   
    
    

    // Exibir página de cadastro
    @GetMapping("/cadastroSerie")
        public String novoConteudoForm(Model model, HttpSession session) {
            String tipoUsuario = (String) session.getAttribute("tipoUsuario");

            if (tipoUsuario == null) {
                return "redirect:/login"; // se não estiver logado
            }

            if (!tipoUsuario.equals("admin")) {
                return "redirect:/home?acessoNegado"; // se não for admin
            }

            model.addAttribute("conteudo", new Conteudo());
            model.addAttribute("paginaAtual", "cadastroSerie");
            return "cadastroSerie";
        }

    // Salvar novo conteúdo
    @PostMapping("/cadastroSerie/salvar")
    public String salvarConteudo(Conteudo conteudo) {
        conteudoRepository.save(conteudo);
        return "redirect:/cadastroSerie?sucesso";
    }

    // Listar todos os conteúdos
    @GetMapping("/lista")
    public String listarConteudos(Model model) {
        List<Conteudo> conteudos = conteudoRepository.findAll();
        model.addAttribute("paginaAtual", "lista");
        model.addAttribute("conteudos", conteudos);
        return "lista";
    }
    
    // Buscar conteúdo pelo nome (para avaliações)
    @GetMapping("/buscar")
    public String buscarConteudoPorNome(@RequestParam("titulo") String titulo, Model model) {
        List<Conteudo> resultados = conteudoRepository.findByTituloContainingIgnoreCase(titulo);

        if (!resultados.isEmpty()) {
            // Caso encontre vários, vamos pegar o primeiro só para preencher os campos de avaliação
            Conteudo conteudo = resultados.get(0);
            model.addAttribute("conteudo", conteudo);
            model.addAttribute("mensagem", "✅ Conteúdo encontrado!");
        } else {
            model.addAttribute("mensagem", "⚠️ Nenhum conteúdo encontrado.");
        }

        return "avaliacoes";
    }
}
