/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.streaming.servicoStreaming.repository;

import com.streaming.servicoStreaming.model.Conteudo;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Duwann
 */
public interface ConteudoRepository extends JpaRepository<Conteudo, Integer> {
    List<Conteudo> findByTituloContainingIgnoreCase(String titulo);
    List<Conteudo> findByTipoConteudoIgnoreCase(String conteudo);
    Optional<Conteudo> findByTituloIgnoreCase(String titulo);
}
