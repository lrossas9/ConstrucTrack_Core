package com.constructrack.web.service;

import com.constructrack.web.model.Usuario;
import com.constructrack.web.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UsuarioServiceTest {

    private UsuarioRepository usuarioRepository;
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        usuarioRepository = Mockito.mock(UsuarioRepository.class);
        usuarioService = new UsuarioService(usuarioRepository);
    }

    @Test
    void crear_debeLanzarExcepcionSiUsernameExiste() {
        Usuario u = new Usuario("juan", "pass", "Juan", "P", "juan@example.com", "ADMIN");
        when(usuarioRepository.existsByUsername("juan")).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> usuarioService.crear(u));
        assertTrue(ex.getMessage().toLowerCase().contains("nombre de usuario"));
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void crear_debeLanzarExcepcionSiEmailExiste() {
        Usuario u = new Usuario("pablo", "pass", "Pablo", "A", "p@example.com", "EMPLEADO");
        when(usuarioRepository.existsByUsername("pablo")).thenReturn(false);
        when(usuarioRepository.existsByEmail("p@example.com")).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> usuarioService.crear(u));
        assertTrue(ex.getMessage().toLowerCase().contains("email"));
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void crear_debeGuardarCuandoNoHayConflicto() {
        Usuario u = new Usuario("ana", "pass", "Ana", "B", "ana@example.com", "EMP");
        when(usuarioRepository.existsByUsername("ana")).thenReturn(false);
        when(usuarioRepository.existsByEmail("ana@example.com")).thenReturn(false);
        Usuario saved = new Usuario("ana", "pass", "Ana", "B", "ana@example.com", "EMP");
        saved.setId(3L);
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(saved);

        Usuario result = usuarioService.crear(u);
        assertNotNull(result);
        assertEquals(3L, result.getId());
        verify(usuarioRepository, times(1)).save(u);
    }

    @Test
    void obtenerPorUsername_debeRetornarOpcional() {
        Usuario u = new Usuario("sel", "p", "S", "L", "s@example.com", "EMP");
        u.setId(11L);
        when(usuarioRepository.findByUsername("sel")).thenReturn(Optional.of(u));

        Optional<Usuario> opt = usuarioService.obtenerPorUsername("sel");
        assertTrue(opt.isPresent());
        assertEquals(11L, opt.get().getId());
    }
}
