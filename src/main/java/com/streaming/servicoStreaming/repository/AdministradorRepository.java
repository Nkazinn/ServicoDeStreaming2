/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.streaming.servicoStreaming.repository;

import com.streaming.servicoStreaming.model.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Duwann
 */
public interface AdministradorRepository extends JpaRepository<Administrador, Integer> {
    Administrador findByEmailAndSenha(String email, String senha);
}
