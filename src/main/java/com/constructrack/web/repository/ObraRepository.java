package com.constructrack.web.repository;

import com.constructrack.web.model.Obra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la entidad Obra. Provee operaciones CRUD sin código extra
 * gracias a Spring Data JPA.
 */
@Repository
public interface ObraRepository extends JpaRepository<Obra, Long> {
    // Aquí puedes añadir consultas personalizadas si se requieren, por ejemplo:
    // List<Obra> findByNombreContainingIgnoreCase(String clave);
}
