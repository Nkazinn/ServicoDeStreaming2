/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.streaming.servicoStreaming.repository;

import com.streaming.servicoStreaming.model.UsuarioAdministrador;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Duwann
 */
public interface UsuarioAdministradorRepository extends JpaRepository<UsuarioAdministrador, Integer>{
    List<UsuarioAdministrador> findByAdministradorId(Integer administradorId);
    List<UsuarioAdministrador> findByUsuarioId(Integer usuarioId);
}
