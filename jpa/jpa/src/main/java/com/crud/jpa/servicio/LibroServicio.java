package com.crud.jpa.servicio;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.crud.jpa.entidad.Libro;

public interface LibroServicio {
	List<Libro> obtenerLibros();
	Libro obtenerLibroPorId(Long id);
	void agregarLibro(Libro libro);
	void actualizarLibro(Libro libro);
	void eliminarLibro(Long id);
	
	// --- NUEVOS MÉTODOS DE PAGINACIÓN ---
	Page<Libro> listarTodosLosLibros(Pageable pageable);
	Page<Libro> buscarLibrosPorTitulo(String titulo, Pageable pageable);
	Page<Libro> buscarLibrosContienenTitulo(String titulo, Pageable pageable);
}
