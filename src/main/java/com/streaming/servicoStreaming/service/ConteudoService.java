/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.service;

import com.streaming.servicoStreaming.model.Conteudo;
import com.streaming.servicoStreaming.repository.ConteudoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Duwann
 */

@Service
public class ConteudoService {

    @Autowired
    private ConteudoRepository conteudoRepository;

    public List<Conteudo> listarTodos() {
        return conteudoRepository.findAll();
    }

    public Conteudo buscarPorId(Integer id) {
        return conteudoRepository.findById(id).orElse(null);
    }

    public List<Conteudo> buscarPorTitulo(String titulo) {
        return conteudoRepository.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Conteudo> buscarPorTipo(String tipo) {
        return conteudoRepository.findByTipoConteudoIgnoreCase(tipo);
    }

    public Conteudo atualizar(Integer id, Conteudo atualizado) {
        Conteudo existente = buscarPorId(id);
        if (existente != null) {
            existente.setTipoConteudo(atualizado.getTipoConteudo());
            existente.setTitulo(atualizado.getTitulo());
            existente.setQuantiEpisodio(atualizado.getQuantiEpisodio());
            existente.setDataLancamento(atualizado.getDataLancamento());
            existente.setAutor(atualizado.getAutor());
            existente.setDescricao(atualizado.getDescricao());
            return conteudoRepository.save(existente);
        }
        return null;
    }

    public Conteudo salvar(Conteudo conteudo) {
        return conteudoRepository.save(conteudo);
    }

    public void deletar(Integer id) {
        conteudoRepository.deleteById(id);
    }
}
