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
@Table(name = "conteudos")
public class Conteudo {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="tipoconteudo", length=90, nullable=false)
    private String tipoConteudo;

    @Column(length=100, nullable=false)
    private String titulo;

    @Column(name="quanti_episodio_etc", length=30, nullable=false)
    private String quantiEpisodio;

    @Column(name="data_lancamento", nullable=false)
    private LocalDate dataLancamento;

    @Column(length=90, nullable=false)
    private String autor;

    @Column(columnDefinition="TEXT", nullable=false)
    private String descricao;
    
    @Column(length=255)
    private String url;
    
}
