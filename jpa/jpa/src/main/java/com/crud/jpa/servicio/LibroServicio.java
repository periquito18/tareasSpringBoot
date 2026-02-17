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
	Page<Libro> obtenerLibrosPagina(Pageable pageable);
}
