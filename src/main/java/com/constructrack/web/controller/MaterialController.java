package com.constructrack.web.controller;

import com.constructrack.web.model.Material;
import com.constructrack.web.service.MaterialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar Material.
 */
@RestController
@RequestMapping("/api/materiales")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping
    public List<Material> listar() {
        return materialService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Material> obtener(@PathVariable Long id) {
        return materialService.obtener(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public List<Material> buscarPorNombre(@RequestParam String nombre) {
        return materialService.buscarPorNombre(nombre);
    }

    @GetMapping("/bajo-stock")
    public List<Material> listarBajoStock() {
        return materialService.listarBajoStock();
    }

    @PostMapping
    public ResponseEntity<Material> crear(@RequestBody Material material) {
        Material created = materialService.crear(material);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Material> actualizar(@PathVariable Long id, @RequestBody Material material) {
        Material updated = materialService.actualizar(id, material);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        materialService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}