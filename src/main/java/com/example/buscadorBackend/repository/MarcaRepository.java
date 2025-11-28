package com.example.buscadorBackend.repository;

import com.example.buscadorBackend.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
}
