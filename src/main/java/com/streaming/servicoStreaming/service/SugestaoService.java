/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.service;

import com.streaming.servicoStreaming.model.Sugestao;
import com.streaming.servicoStreaming.repository.SugestaoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Duwann
 */

@Service
public class SugestaoService {
    
@Autowired
    private SugestaoRepository sugestaoRepository;

    public List<Sugestao> listarTodos() {
        return sugestaoRepository.findAll();
    }

    public Sugestao buscarPorId(Integer id) {
        return sugestaoRepository.findById(id).orElse(null);
    }

    public Sugestao salvar(Sugestao sugestao) {
        return sugestaoRepository.save(sugestao);
    }

    public Sugestao atualizar(Integer id, Sugestao sugestaoAtualizada) {
        Sugestao existente = buscarPorId(id);
        if (existente != null) {
            existente.setNome(sugestaoAtualizada.getNome());
            existente.setDataHora(sugestaoAtualizada.getDataHora());
            existente.setDescricao(sugestaoAtualizada.getDescricao());
            existente.setUsuario(sugestaoAtualizada.getUsuario());
            return sugestaoRepository.save(existente);
        }
        return null;
    }
    
//    public void deletar(Integer id) {
//        sugestaoRepository.deleteById(id);
//    }
}
