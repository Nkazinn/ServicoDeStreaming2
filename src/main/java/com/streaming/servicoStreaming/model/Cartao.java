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
@Table(name = "cartoes")
public class Cartao {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length=16, nullable=false)
    private String numero;

    @Column(name="nome_titular", length=90, nullable=false)
    private String nomeTitular;

    @Column(length=7, nullable=false)
    private String validade;

    @Column(name="codigo_seguranca", length=4, nullable=false)
    private String codigoSeguranca;

    @Column(length=20, nullable=false)
    private String tipo;

    @Column(name="usuario_id", nullable=false)
    private Integer usuarioId;
    
}
