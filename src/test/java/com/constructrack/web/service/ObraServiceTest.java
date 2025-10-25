package com.constructrack.web.service;

import com.constructrack.web.model.Obra;
import com.constructrack.web.repository.ObraRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ObraServiceTest {

    private ObraRepository obraRepository;
    private ObraService obraService;

    @BeforeEach
    void setUp() {
        obraRepository = Mockito.mock(ObraRepository.class);
        obraService = new ObraService(obraRepository);
    }

    @Test
    void listar_debeDevolverTodasLasObras() {
        when(obraRepository.findAll()).thenReturn(List.of(new Obra("Obra A", "Desc A")));
        List<Obra> result = obraService.listar();
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(obraRepository, times(1)).findAll();
    }

    @Test
    void crear_debeGuardarYDevolverObra() {
        Obra input = new Obra("Obra B", "Desc B");
        Obra saved = new Obra("Obra B", "Desc B");
        saved.setId(5L);
        when(obraRepository.save(any(Obra.class))).thenReturn(saved);

        Obra result = obraService.crear(input);
        assertNotNull(result);
        assertEquals(5L, result.getId());
        verify(obraRepository, times(1)).save(input);
    }

    @Test
    void obtener_debeRetornarOpcionalCuandoExiste() {
        Obra o = new Obra("Obra C", "Desc C");
        o.setId(7L);
        when(obraRepository.findById(7L)).thenReturn(Optional.of(o));

        Optional<Obra> opt = obraService.obtener(7L);
        assertTrue(opt.isPresent());
        assertEquals(7L, opt.get().getId());
    }

    @Test
    void actualizar_debeModificarCuandoExiste() {
        Obra existing = new Obra("Antigua", "Old");
        existing.setId(10L);
        when(obraRepository.findById(10L)).thenReturn(Optional.of(existing));

        Obra dto = new Obra("Nueva", "Nueva desc");
        when(obraRepository.save(any(Obra.class))).thenAnswer(inv -> inv.getArgument(0));

        Obra updated = obraService.actualizar(10L, dto);
        assertNotNull(updated);
        assertEquals("Nueva", updated.getNombre());
        verify(obraRepository, times(1)).save(existing);
    }

    @Test
    void eliminar_debeInvocarDeleteById() {
        doNothing().when(obraRepository).deleteById(20L);
        obraService.eliminar(20L);
        verify(obraRepository, times(1)).deleteById(20L);
    }
}
