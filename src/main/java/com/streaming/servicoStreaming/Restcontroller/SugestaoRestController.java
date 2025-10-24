/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.Restcontroller;

import com.streaming.servicoStreaming.model.Sugestao;
import com.streaming.servicoStreaming.service.SugestaoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Duwann
 */

@RestController
@RequestMapping("/api/sugestoes")
public class SugestaoRestController {
    
    @Autowired
    private SugestaoService sugestaoService;

    @GetMapping
    public List<Sugestao> listar() {
        return sugestaoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sugestao> buscarPorId(@PathVariable Integer id) {
        Sugestao sugestao = sugestaoService.buscarPorId(id);
        return (sugestao != null) ? ResponseEntity.ok(sugestao) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Sugestao salvar(@RequestBody Sugestao sugestao) {
        return sugestaoService.salvar(sugestao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sugestao> atualizar(@PathVariable Integer id, @RequestBody Sugestao sugestao) {
        Sugestao atualizado = sugestaoService.atualizar(id, sugestao);
        return (atualizado != null) ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
//        sugestaoService.deletar(id);
//        return ResponseEntity.noContent().build();
//    }
}
