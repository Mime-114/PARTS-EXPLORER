package com.example.buscadorBackend.repository;

// CategoriaRepository.java

import com.example.buscadorBackend.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}

