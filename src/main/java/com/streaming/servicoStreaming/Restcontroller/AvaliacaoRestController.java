/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.Restcontroller;

import com.streaming.servicoStreaming.model.Avaliacao;
import com.streaming.servicoStreaming.service.AvaliacaoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Duwann
 */

@RestController
@RequestMapping("/api/avaliacoes")
public class AvaliacaoRestController {
    
    @Autowired
    private AvaliacaoService avaliacaoService;

    @GetMapping
    public List<Avaliacao> listar() {
        return avaliacaoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Avaliacao> buscarPorId(@PathVariable Integer id) {
        Avaliacao avaliacao = avaliacaoService.buscarPorId(id);
        return (avaliacao != null) ? ResponseEntity.ok(avaliacao) : ResponseEntity.notFound().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Avaliacao> buscarPorUsuario(@PathVariable Integer usuarioId) {
        return avaliacaoService.buscarPorUsuario(usuarioId);
    }

    @GetMapping("/conteudo/{conteudoId}")
    public List<Avaliacao> buscarPorConteudo(@PathVariable Integer conteudoId) {
        return avaliacaoService.buscarPorConteudo(conteudoId);
    }

    @PostMapping
    public Avaliacao salvar(@RequestBody Avaliacao avaliacao) {
        return avaliacaoService.salvar(avaliacao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Avaliacao> atualizar(@PathVariable Integer id, @RequestBody Avaliacao avaliacao) {
        Avaliacao atualizado = avaliacaoService.atualizar(id, avaliacao);
        return (atualizado != null) ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        avaliacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    
}
