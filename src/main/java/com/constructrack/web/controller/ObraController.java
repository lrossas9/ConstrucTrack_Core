package com.constructrack.web.controller;

import com.constructrack.web.model.Obra;
import com.constructrack.web.service.ObraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST simple para gestionar Obra.
 * Endpoints:
 *  GET /api/obras       -> listar
 *  GET /api/obras/{id}  -> obtener por id
 *  POST /api/obras      -> crear
 *  PUT /api/obras/{id}  -> actualizar
 *  DELETE /api/obras/{id} -> eliminar
 */
@RestController
@RequestMapping("/api/obras")
public class ObraController {

    private final ObraService obraService;

    public ObraController(ObraService obraService) {
        this.obraService = obraService;
    }

    @GetMapping
    public List<Obra> listar() {
        return obraService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Obra> obtener(@PathVariable Long id) {
        return obraService.obtener(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Obra> crear(@RequestBody Obra obra) {
        Obra created = obraService.crear(obra);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Obra> actualizar(@PathVariable Long id, @RequestBody Obra dto) {
        Obra updated = obraService.actualizar(id, dto);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        obraService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
