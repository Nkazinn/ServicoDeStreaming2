/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.service;

import com.streaming.servicoStreaming.model.Cartao;
import com.streaming.servicoStreaming.repository.CartaoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Duwann
 */

@Service
public class CartaoService {
    
@Autowired
    private CartaoRepository cartaoRepository;

    public List<Cartao> listarTodos() {
        return cartaoRepository.findAll();
    }

    public Cartao buscarPorId(Integer id) {
        return cartaoRepository.findById(id).orElse(null);
    }

    public List<Cartao> buscarPorUsuario(Integer usuarioId) {
        return cartaoRepository.findByUsuarioId(usuarioId);
    }

    public Cartao salvar(Cartao cartao) {
        return cartaoRepository.save(cartao);
    }

    public Cartao atualizar(Integer id, Cartao cartaoAtualizado) {
        Cartao existente = buscarPorId(id);
        if (existente != null) {
            existente.setNumero(cartaoAtualizado.getNumero());
            existente.setNomeTitular(cartaoAtualizado.getNomeTitular());
            existente.setValidade(cartaoAtualizado.getValidade());
            existente.setCodigoSeguranca(cartaoAtualizado.getCodigoSeguranca());
            existente.setTipo(cartaoAtualizado.getTipo());
            existente.setUsuarioId(cartaoAtualizado.getUsuarioId());
            return cartaoRepository.save(existente);
        }
        return null;
    }

    public void deletar(Integer id) {
        cartaoRepository.deleteById(id);
    }
}
