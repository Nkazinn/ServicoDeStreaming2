/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.streaming.servicoStreaming.repository;

import com.streaming.servicoStreaming.model.UsuarioModerador;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Duwann
 */
public interface UsuarioModeradorRepository extends JpaRepository<UsuarioModerador, Integer>{
    List<UsuarioModerador> findByModeradorId(Integer moderadorId);
    List<UsuarioModerador> findByUsuarioId(Integer usuarioId);
}
