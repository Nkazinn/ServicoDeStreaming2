/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.Restcontroller;

import com.streaming.servicoStreaming.model.Cartao;
import com.streaming.servicoStreaming.service.CartaoService;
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
@RequestMapping("/api/cartoes")
public class CartaoRestController {
    
    @Autowired
    private CartaoService cartaoService;

    @GetMapping
    public List<Cartao> listar() {
        return cartaoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cartao> buscarPorId(@PathVariable Integer id) {
        Cartao cartao = cartaoService.buscarPorId(id);
        return (cartao != null) ? ResponseEntity.ok(cartao) : ResponseEntity.notFound().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Cartao> buscarPorUsuario(@PathVariable Integer usuarioId) {
        return cartaoService.buscarPorUsuario(usuarioId);
    }

    @PostMapping
    public Cartao salvar(@RequestBody Cartao cartao) {
        return cartaoService.salvar(cartao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cartao> atualizar(@PathVariable Integer id, @RequestBody Cartao cartao) {
        Cartao atualizado = cartaoService.atualizar(id, cartao);
        return (atualizado != null) ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        cartaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
