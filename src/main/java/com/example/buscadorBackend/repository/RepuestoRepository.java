package com.example.buscadorBackend.repository;

import com.example.buscadorBackend.model.Repuesto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepuestoRepository extends JpaRepository<Repuesto, Long> {


    //Solo por código (LIKE, sin importar mayúsculas)
    List<Repuesto> findByCodigoContainingIgnoreCase(String codigo);

    // Solo por nombre (LIKE, sin importar mayúsculas)
    List<Repuesto> findByNombreContainingIgnoreCase(String nombre);
}
