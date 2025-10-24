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
@Table(name = "avaliacoes")
public class Avaliacao {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="usuario_id", nullable=false)
    private Integer usuarioId;

    @Column(name="conteudo_id", nullable=false)
    private Integer conteudoId;

    @Column(nullable=false)
    private Integer nota;
    
}
