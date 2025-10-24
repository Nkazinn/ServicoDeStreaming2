/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.service;

import com.streaming.servicoStreaming.model.Avaliacao;
import com.streaming.servicoStreaming.repository.AvaliacaoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Duwann
 */

@Service
public class AvaliacaoService {
    
    @Autowired
    private AvaliacaoRepository avaliacaoRepository;

    public List<Avaliacao> listarTodos() {
        return avaliacaoRepository.findAll();
    }

    public Avaliacao buscarPorId(Integer id) {
        return avaliacaoRepository.findById(id).orElse(null);
    }

    public List<Avaliacao> buscarPorConteudo(Integer conteudoId) {
        return avaliacaoRepository.findByConteudoId(conteudoId);
    }

    public List<Avaliacao> buscarPorUsuario(Integer usuarioId) {
        return avaliacaoRepository.findByUsuarioId(usuarioId);
    }

    public Avaliacao salvar(Avaliacao avaliacao) {
        return avaliacaoRepository.save(avaliacao);
    }

    public Avaliacao atualizar(Integer id, Avaliacao atualizado) {
        Avaliacao existente = buscarPorId(id);
        if (existente != null) {
            existente.setUsuarioId(atualizado.getUsuarioId());
            existente.setConteudoId(atualizado.getConteudoId());
            existente.setNota(atualizado.getNota());
            return avaliacaoRepository.save(existente);
        }
        return null;
    }

    public void deletar(Integer id) {
        avaliacaoRepository.deleteById(id);
    }
}
