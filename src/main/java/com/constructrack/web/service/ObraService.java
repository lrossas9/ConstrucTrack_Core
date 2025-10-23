package com.constructrack.web.service;

import com.constructrack.web.model.Obra;
import com.constructrack.web.repository.ObraRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que encapsula la lógica de negocio para Obra.
 * Aquí mantenemos el código sencillo y documentado.
 */
@Service
public class ObraService {

    private final ObraRepository obraRepository;

    public ObraService(ObraRepository obraRepository) {
        this.obraRepository = obraRepository;
    }

    public List<Obra> listar() {
        return obraRepository.findAll();
    }

    public Optional<Obra> obtener(Long id) {
        return obraRepository.findById(id);
    }

    public Obra crear(Obra obra) {
        return obraRepository.save(obra);
    }

    public Obra actualizar(Long id, Obra dto) {
        Optional<Obra> opt = obraRepository.findById(id);
        if (opt.isPresent()) {
            Obra existing = opt.get();
            existing.setNombre(dto.getNombre());
            existing.setDescripcion(dto.getDescripcion());
            return obraRepository.save(existing);
        }
        return null; // en producción lanzar excepción o manejar mejor
    }

    public void eliminar(Long id) {
        obraRepository.deleteById(id);
    }
}
