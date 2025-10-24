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
import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author Duwann
 */

@Data
@Entity
@Table(name = "usuarios")
public class Usuario {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable=false, length=90)
    private String nome;

    @Column(nullable=false, length=120, unique=true)
    private String email;

    @Column(nullable=false, length=100)
    private String senha;

    @Column(name="data_nascimento")
    private LocalDate dataNascimento;

    @Column(name="possui_pacote", length=3)
    private String possuiPacote = "Não";

    @Column(name = "tipo", length=20, nullable=false)
    private String tipo = "usuario";
    
    @Column(name="pacote_id")
    private Integer pacoteId = null; 

}
