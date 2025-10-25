package com.constructrack.web.repository;

import com.constructrack.web.model.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para la entidad Material.
 */
@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {
    List<Material> findByNombreContainingIgnoreCase(String nombre);
    List<Material> findByStockActualLessThanEqual(Integer stockMinimo);
}