/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.service;

import com.streaming.servicoStreaming.model.Pacote;
import com.streaming.servicoStreaming.repository.PacoteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Duwann
 */

@Service
public class PacoteService {
    
    @Autowired
    private PacoteRepository pacoteRepository;

    public List<Pacote> listarTodos() {
        return pacoteRepository.findAll();
    }

    public Pacote buscarPorId(Integer id) {
        return pacoteRepository.findById(id).orElse(null);
    }

    public Pacote salvar(Pacote pacote) {
        return pacoteRepository.save(pacote);
    }

    public Pacote atualizar(Integer id, Pacote atualizado) {
        Pacote existente = buscarPorId(id);
        if (existente != null) {
            existente.setNome(atualizado.getNome());
            existente.setDescricao(atualizado.getDescricao());
            existente.setValor(atualizado.getValor());
            return pacoteRepository.save(existente);
        }
        return null;
    }

//    public void deletar(Integer id) {
//        pacoteRepository.deleteById(id);
//    }
}
