/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.streaming.servicoStreaming.repository;

import com.streaming.servicoStreaming.model.Avaliacao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Duwann
 */
public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Integer>{
    List<Avaliacao> findByConteudoId(Integer conteudoId);
    List<Avaliacao> findByUsuarioId(Integer usuarioId);
}
