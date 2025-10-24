/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.model.abstracts;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 *
 * @author Duwann
 */

@Data
@AllArgsConstructor
public class AvaliacaoMediaDTO {
    
    private String nomeConteudo;
    private Double notaMedia;
}
