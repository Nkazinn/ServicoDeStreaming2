/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.Restcontroller;

import com.streaming.servicoStreaming.model.Pacote;
import com.streaming.servicoStreaming.service.PacoteService;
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
@RequestMapping("/api/pacotes")
public class PacoteRestController {
    
    @Autowired
    private PacoteService pacoteService;

    @GetMapping
    public List<Pacote> listar() {
        return pacoteService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pacote> buscarPorId(@PathVariable Integer id) {
        Pacote pacote = pacoteService.buscarPorId(id);
        return (pacote != null) ? ResponseEntity.ok(pacote) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Pacote salvar(@RequestBody Pacote pacote) {
        return pacoteService.salvar(pacote);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pacote> atualizar(@PathVariable Integer id, @RequestBody Pacote pacote) {
        Pacote atualizado = pacoteService.atualizar(id, pacote);
        return (atualizado != null) ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
//        pacoteService.deletar(id);
//        return ResponseEntity.noContent().build();
//    }
    
}
