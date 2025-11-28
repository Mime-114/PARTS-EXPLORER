package com.example.buscadorBackend.repository;

import com.example.buscadorBackend.model.ImagenRepuesto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImagenRepuestoRepository extends JpaRepository<ImagenRepuesto, Long> {

    // Para obtener o borrar imágenes de un repuesto
    List<ImagenRepuesto> findByRepuestoId(Long repuestoId);

    void deleteByRepuestoId(Long repuestoId);
}
