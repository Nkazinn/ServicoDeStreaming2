/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 *
 * @author Duwann
 */

@Data 
@Entity
@Table(name = "moderadores")
public class Moderador {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable=false, length=90)
    private String nome;

    @Column(nullable=false, length=100)
    private String senha;

    @Column(nullable=false, length=120)
    private String email;

    @Column(name = "administrador_id", nullable = false)
    private Integer administradorId; // relacionamento simplificado
}
