package com.crud.jpa.repositorio;

import com.crud.jpa.entidad.Libro;

import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface LibroRepositorio extends JpaRepository<Libro, Long> {
	
	List<Libro> findByTitulo(String titulo);
	
	Page<Libro> findAll(Pageable pageable);
	Page<Libro> findByTitulo(String titulo, Pageable pageable);
	Page<Libro> findByTituloContaining(String titulo, Pageable pageable);
}
