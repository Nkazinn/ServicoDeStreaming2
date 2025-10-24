/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.streaming.servicoStreaming.service;

import com.streaming.servicoStreaming.model.Administrador;
import com.streaming.servicoStreaming.model.Moderador;
import com.streaming.servicoStreaming.model.Usuario;
import com.streaming.servicoStreaming.repository.AdministradorRepository;
import com.streaming.servicoStreaming.repository.ModeradorRepository;
import com.streaming.servicoStreaming.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Duwann
 */

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AdministradorRepository administradorRepository;

    @Autowired
    private ModeradorRepository moderadorRepository;

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario salvar(Usuario usuario) {
        String senhaCriptografada = criptografarSenha(usuario.getSenha());
        usuario.setSenha(senhaCriptografada);
        return usuarioRepository.save(usuario);
    }

    public String criptografarSenha(String senha) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(senha.getBytes());
            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Erro ao criptografar senha: " + e.getMessage());
        }
    }


    public Usuario atualizar(Integer id, Usuario usuarioAtualizado) {
        Usuario existente = buscarPorId(id);
        if (existente != null) {
            existente.setNome(usuarioAtualizado.getNome());
            existente.setEmail(usuarioAtualizado.getEmail());
            existente.setSenha(usuarioAtualizado.getSenha());
            existente.setDataNascimento(usuarioAtualizado.getDataNascimento());
            existente.setPossuiPacote(usuarioAtualizado.getPossuiPacote());
            existente.setPacoteId(usuarioAtualizado.getPacoteId());
            existente.setTipo(usuarioAtualizado.getTipo());
            return usuarioRepository.save(existente);
        }
        return null;
    }

    public void deletar(Integer id) {
        usuarioRepository.deleteById(id);
    }

    public Usuario buscarPorEmailESenha(String email, String senha) {
        String senhaCriptografada = criptografarSenha(senha);
        return usuarioRepository.findByEmailAndSenha(email, senhaCriptografada);
    }

    // ---- Sessões separadas ----
    public Usuario usuarioLogado(HttpSession session) {
        return (Usuario) session.getAttribute("usuarioLogado");
    }

    public Administrador adminLogado(HttpSession session) {
        return (Administrador) session.getAttribute("adminLogado");
    }

    public Moderador moderadorLogado(HttpSession session) {
        return (Moderador) session.getAttribute("moderadorLogado");
    }

    // ---- Autenticação ----
    public Object autenticar(String email, String senha) {
        String senhaCriptografada = criptografarSenha(senha);

        Administrador admin = administradorRepository.findByEmailAndSenha(email, senhaCriptografada);
        if (admin != null) return admin;

        Moderador mod = moderadorRepository.findByEmailAndSenha(email, senhaCriptografada);
        if (mod != null) return mod;

        Usuario user = usuarioRepository.findByEmailAndSenha(email, senhaCriptografada);
        return user;
    }

    // ---- Tipo de usuário ----
    public String getTipoUsuario(Object usuario) {
        if (usuario instanceof Administrador) return "admin";
        if (usuario instanceof Moderador) return "moderador";
        return "usuario";
    }
}
