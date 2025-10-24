    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package com.streaming.servicoStreaming.controller;

    import com.streaming.servicoStreaming.model.Administrador;
    import com.streaming.servicoStreaming.model.Avaliacao;
    import com.streaming.servicoStreaming.model.abstracts.AvaliacaoMediaDTO;
    import com.streaming.servicoStreaming.model.Conteudo;
    import com.streaming.servicoStreaming.model.Moderador;
    import com.streaming.servicoStreaming.model.Usuario;
    import com.streaming.servicoStreaming.repository.AvaliacaoRepository;
    import com.streaming.servicoStreaming.repository.ConteudoRepository;
    import com.streaming.servicoStreaming.service.UsuarioService;
    import jakarta.servlet.http.HttpSession;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Map;
    import java.util.Optional;
    import java.util.stream.Collectors;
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
    @RequestMapping("/avaliacoes")
    public class AvaliacaoController {

        @Autowired
        private ConteudoRepository conteudoRepository;

        @Autowired
        private AvaliacaoRepository avaliacaoRepository;

        @Autowired
        private UsuarioService usuarioService;

    // Página principal de avaliações: já lista todas as médias
    @GetMapping()
    public String paginaAvaliacoes(Model model, HttpSession session) {
        List<Avaliacao> avaliacoes = avaliacaoRepository.findAll();

        Map<Integer, List<Avaliacao>> avaliacoesPorConteudo = avaliacoes.stream()
                .collect(Collectors.groupingBy(Avaliacao::getConteudoId));

        List<AvaliacaoMediaDTO> medias = new ArrayList<>();
        for (Map.Entry<Integer, List<Avaliacao>> entry : avaliacoesPorConteudo.entrySet()) {
            Integer conteudoId = entry.getKey();
            List<Avaliacao> lista = entry.getValue();
            double media = lista.stream().mapToInt(Avaliacao::getNota).average().orElse(0);

            String nomeConteudo = conteudoRepository.findById(conteudoId)
                    .map(Conteudo::getTitulo)
                    .orElse("Conteúdo não encontrado");

            medias.add(new AvaliacaoMediaDTO(nomeConteudo, media));
        }

        model.addAttribute("paginaAtual", "avaliacoes");
        model.addAttribute("avaliacoes", medias);

        // Sessões separadas
        model.addAttribute("usuarioLogado", usuarioService.usuarioLogado(session));
        model.addAttribute("adminLogado", usuarioService.adminLogado(session));
        model.addAttribute("moderadorLogado", usuarioService.moderadorLogado(session));

        return "avaliacoes"; // avaliacoes.html
    }

    // Salvar nova avaliação
    @PostMapping("/salvar")
    public String salvarAvaliacao(Avaliacao avaliacao,
                              HttpSession session,
                              RedirectAttributes redirectAttrs) {

    Usuario usuario = usuarioService.usuarioLogado(session);
    Administrador admin = usuarioService.adminLogado(session);
    Moderador moderador = usuarioService.moderadorLogado(session);

    if (usuario == null && admin == null && moderador == null) {
        redirectAttrs.addFlashAttribute("mensagem", "⚠️ Você precisa estar logado para avaliar!");
        return "redirect:/avaliacoes";
    }

    if (avaliacao.getConteudoId() == null) {
        redirectAttrs.addFlashAttribute("mensagem", "⚠️ Pesquise o conteúdo antes de avaliar!");
        return "redirect:/avaliacoes";
    }

    if (avaliacao.getNota() == null) {
        redirectAttrs.addFlashAttribute("mensagem", "⚠️ Informe a nota!");
        return "redirect:/avaliacoes";
    }

    if (usuario != null) avaliacao.setUsuarioId(usuario.getId());

    avaliacaoRepository.save(avaliacao);
    redirectAttrs.addFlashAttribute("mensagem", "✅ Avaliação enviada com sucesso!");
    return "redirect:/avaliacoes";
 }

    // Editar avaliação
    @GetMapping("/{id}/editar")
    public String editarAvaliacaoForm(@PathVariable Integer id, Model model, HttpSession session) {
        Optional<Avaliacao> opt = avaliacaoRepository.findById(id);
        if (opt.isEmpty()) {
            return "redirect:/avaliacoes";
        }

        model.addAttribute("avaliacao", opt.get());

        // Sessões separadas
        model.addAttribute("usuarioLogado", usuarioService.usuarioLogado(session));
        model.addAttribute("adminLogado", usuarioService.adminLogado(session));
        model.addAttribute("moderadorLogado", usuarioService.moderadorLogado(session));

        return "avaliacoes";
    }

    @PostMapping("/{id}/salvar")
    public String salvarEdicaoAvaliacao(@PathVariable Integer id, Avaliacao atualizado) {
        Optional<Avaliacao> opt = avaliacaoRepository.findById(id);
        if (opt.isPresent()) {
            Avaliacao existente = opt.get();
            existente.setUsuarioId(atualizado.getUsuarioId());
            existente.setConteudoId(atualizado.getConteudoId());
            existente.setNota(atualizado.getNota());
            avaliacaoRepository.save(existente);
        }
        return "redirect:/avaliacoes";
    }

    // Deletar avaliação
    @PostMapping("/{id}/deletar")
    public String deletarAvaliacao(@PathVariable Integer id) {
        avaliacaoRepository.deleteById(id);
        return "redirect:/avaliacoes";
    }
}
