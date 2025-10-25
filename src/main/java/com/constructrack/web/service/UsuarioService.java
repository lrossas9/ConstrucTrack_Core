package com.constructrack.web.service;

import com.constructrack.web.model.Usuario;
import com.constructrack.web.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que encapsula la lógica de negocio para Usuario.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> obtener(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> obtenerPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    public Usuario crear(Usuario usuario) {
        // Validar que no exista el username ni email
        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya existe");
        }
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        // TODO: Encriptar contraseña antes de guardar
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizar(Long id, Usuario dto) {
        Optional<Usuario> opt = usuarioRepository.findById(id);
        if (opt.isPresent()) {
            Usuario existente = opt.get();
            // Validar username y email solo si cambian
            if (!existente.getUsername().equals(dto.getUsername()) 
                && usuarioRepository.existsByUsername(dto.getUsername())) {
                throw new RuntimeException("El nombre de usuario ya existe");
            }
            if (!existente.getEmail().equals(dto.getEmail()) 
                && usuarioRepository.existsByEmail(dto.getEmail())) {
                throw new RuntimeException("El email ya está registrado");
            }
            
            existente.setNombre(dto.getNombre());
            existente.setApellido(dto.getApellido());
            existente.setEmail(dto.getEmail());
            existente.setUsername(dto.getUsername());
            if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
                // TODO: Encriptar nueva contraseña antes de guardar
                existente.setPassword(dto.getPassword());
            }
            existente.setRol(dto.getRol());
            existente.setActivo(dto.isActivo());
            return usuarioRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}