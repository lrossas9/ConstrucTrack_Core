package com.constructrack.web.service;

import com.constructrack.web.model.Material;
import com.constructrack.web.repository.MaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que encapsula la lógica de negocio para Material.
 */
@Service
public class MaterialService {

    private final MaterialRepository materialRepository;

    public MaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    public List<Material> listar() {
        return materialRepository.findAll();
    }

    public Optional<Material> obtener(Long id) {
        return materialRepository.findById(id);
    }

    public Material crear(Material material) {
        return materialRepository.save(material);
    }

    public Material actualizar(Long id, Material dto) {
        Optional<Material> opt = materialRepository.findById(id);
        if (opt.isPresent()) {
            Material existente = opt.get();
            existente.setNombre(dto.getNombre());
            existente.setDescripcion(dto.getDescripcion());
            existente.setUnidadMedida(dto.getUnidadMedida());
            existente.setPrecioUnitario(dto.getPrecioUnitario());
            existente.setStockActual(dto.getStockActual());
            existente.setStockMinimo(dto.getStockMinimo());
            return materialRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        materialRepository.deleteById(id);
    }

    public List<Material> buscarPorNombre(String nombre) {
        return materialRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Material> listarBajoStock() {
        return materialRepository.findByStockActualLessThanEqual(0);
    }
}