/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.streaming.servicoStreaming.repository;

import com.streaming.servicoStreaming.model.Moderador;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Duwann
 */
public interface ModeradorRepository extends JpaRepository<Moderador, Integer> {
    List<Moderador> findByAdministradorId(Integer administradorId);
    Moderador findByEmailAndSenha(String email, String senha);
}
