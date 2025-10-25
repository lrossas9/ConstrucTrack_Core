package com.constructrack.web.service;

import com.constructrack.web.model.Empleado;
import com.constructrack.web.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que encapsula la lógica de negocio para Empleado.
 */
@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public List<Empleado> listar() {
        return empleadoRepository.findAll();
    }

    public Optional<Empleado> obtener(Long id) {
        return empleadoRepository.findById(id);
    }

    public Optional<Empleado> obtenerPorDocumento(String documento) {
        return empleadoRepository.findByDocumento(documento);
    }

    public Empleado crear(Empleado empleado) {
        if (empleadoRepository.findByDocumento(empleado.getDocumento()).isPresent()) {
            throw new RuntimeException("Ya existe un empleado con ese documento");
        }
        return empleadoRepository.save(empleado);
    }

    public Empleado actualizar(Long id, Empleado dto) {
        Optional<Empleado> opt = empleadoRepository.findById(id);
        if (opt.isPresent()) {
            Empleado existente = opt.get();
            // Validar documento solo si cambia
            if (!existente.getDocumento().equals(dto.getDocumento()) 
                && empleadoRepository.findByDocumento(dto.getDocumento()).isPresent()) {
                throw new RuntimeException("Ya existe un empleado con ese documento");
            }
            
            existente.setNombre(dto.getNombre());
            existente.setApellido(dto.getApellido());
            existente.setDocumento(dto.getDocumento());
            existente.setTipoDocumento(dto.getTipoDocumento());
            existente.setCargo(dto.getCargo());
            existente.setSalario(dto.getSalario());
            existente.setFechaIngreso(dto.getFechaIngreso());
            existente.setTelefono(dto.getTelefono());
            existente.setDireccion(dto.getDireccion());
            existente.setUsuario(dto.getUsuario());
            return empleadoRepository.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        empleadoRepository.deleteById(id);
    }

    public List<Empleado> buscarPorCargo(String cargo) {
        return empleadoRepository.findByCargoIgnoreCase(cargo);
    }

    public List<Empleado> buscarPorNombreOApellido(String termino) {
        return empleadoRepository.findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCase(termino, termino);
    }
}