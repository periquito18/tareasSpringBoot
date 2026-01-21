package com.crud.jpa.repositorio;

import com.crud.jpa.entidad.Libro;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface LibroRepositorio extends JpaRepository<Libro, Long> {
}
