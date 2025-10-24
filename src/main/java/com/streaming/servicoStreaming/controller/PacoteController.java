/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.controller;

import com.streaming.servicoStreaming.model.Administrador;
import com.streaming.servicoStreaming.model.Moderador;
import com.streaming.servicoStreaming.model.Pacote;
import com.streaming.servicoStreaming.model.Usuario;
import com.streaming.servicoStreaming.repository.PacoteRepository;
import com.streaming.servicoStreaming.repository.UsuarioRepository;
import com.streaming.servicoStreaming.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Duwann
 */

@Controller
@RequestMapping("/pacotes")
public class PacoteController {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private PacoteRepository pacoteRepository;
    
    // Página principal de pacotes
    @GetMapping()
    public String pacotes(Model model) {
        model.addAttribute("paginaAtual", "pacotes");
        List<Pacote> pacotes = pacoteRepository.findAll(); // pega todos os pacotes do BD
        model.addAttribute("pacotes", pacotes); // adiciona ao modelo
        return "pacotes"; // renderiza pacotes.html
    }

    // Formulário para criar novo pacote
    @GetMapping("/novo")
    public String novoPacoteForm(Model model) {
        model.addAttribute("pacote", new Pacote());
        return "pacotes"; // pode usar a mesma página com form embutido
    }

    @PostMapping("/salvar")
    public String salvarPacote(Pacote pacote) {
        pacoteRepository.save(pacote);
        return "redirect:/pacotes"; // já vai para a tela principal mostrando a lista
    }

    @GetMapping("/{id}/editar")
    public String editarPacote(@PathVariable Integer id, Model model) {
        Optional<Pacote> opt = pacoteRepository.findById(id);
        if (opt.isEmpty()) return "redirect:/pacotes";
        model.addAttribute("pacote", opt.get());
        return "pacotes";
    }

    @PostMapping("/{id}/salvar")
    public String salvarEdicaoPacote(@PathVariable Integer id, Pacote atualizado) {
        Optional<Pacote> opt = pacoteRepository.findById(id);
        if (opt.isPresent()) {
            Pacote existente = opt.get();
            existente.setNome(atualizado.getNome());
            existente.setValor(atualizado.getValor());
            existente.setDescricao(atualizado.getDescricao());
            pacoteRepository.save(existente);
        }
        return "redirect:/pacotes";
    }

    @PostMapping("/{id}/deletar")
    public String deletarPacote(@PathVariable Integer id) {
        pacoteRepository.deleteById(id);
        return "redirect:/pacotes";
    }
    
    
    @PostMapping("/comprar")
    public String comprarPacote(@RequestParam Integer pacoteId,
            @RequestParam String pagamento,
            @RequestParam String cartao,
            @RequestParam String validade,
            @RequestParam String codigo,
            @RequestParam String nome,
            @RequestParam String cpf,
            @RequestParam String telefone,
            @RequestParam String nascimento, HttpSession session, RedirectAttributes redirectAttributes) {

        // Buscar o pacote
        Pacote pacote = pacoteRepository.findById(pacoteId).orElse(null);
        if (pacote == null) {
            return "redirect:/pacotes?erro"; // pacote não encontrado
        }
        
        Administrador admin = usuarioService.adminLogado(session);
        Moderador mod = usuarioService.moderadorLogado(session);
        Usuario usuarioLogado = usuarioService.usuarioLogado(session); 

        if (usuarioLogado == null && admin == null && mod == null) {
        redirectAttributes.addFlashAttribute("mensagem", "⚠️ Você precisa estar logado para comprar um pacote!");
        return "redirect:/pacotes";
    }
        
        // Buscar usuário logado (exemplo usando serviço de autenticação)
        
        if (usuarioLogado == null) {
            return "redirect:/pacotes?erro=usuario"; // usuário não logado
        }else if (admin != null) {
            redirectAttributes.addFlashAttribute("mensagem", "Você é um administrador, não precisa comprar pacote.");
            return "redirect:/pacotes";
        }else if (mod != null) {
            redirectAttributes.addFlashAttribute("mensagem", "Você é um moderador, não precisa comprar pacote.");
            return "redirect:/pacotes";
        }

        // Atualizar informações do usuário
        usuarioLogado.setPossuiPacote("Sim");
        usuarioLogado.setPacoteId(pacote.getId());

        // Salvar usuário
        usuarioRepository.save(usuarioLogado);
        redirectAttributes.addFlashAttribute("mensagem", "✅ Pacote comprado com sucesso!");
        return "redirect:/pacotes?sucesso";
    }
    
   
}
