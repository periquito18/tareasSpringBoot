package com.crud.jpa.servicio;

import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.crud.jpa.entidad.Libro;
import com.crud.jpa.repositorio.LibroRepositorio;

/**
 * FAKE SERVICIO
 */
@Service
@Profile("jpa") //Esta clase SOLO se activa si el perfil "jpa" está activo
public class LibroServicioImpl implements LibroServicio{

	//@Autowired
	private LibroRepositorio repository;
	
	// Constructor
    public LibroServicioImpl(LibroRepositorio repository) {
        this.repository = repository;
    }
    
    @Override
	public List<Libro> obtenerLibros() {
    	return repository.findAll();
	}

    @Override
	public Libro obtenerLibroPorId(Long id) {
    	return repository.findById(id).orElse(null);
	}

    @Override
	public void agregarLibro(Libro libro) {
    	repository.save(libro);
	}

	@Override
	public void actualizarLibro(Libro libro) {
		//eliminarLibro(libro.getId());
		repository.save(libro);
	}

	@Override
	public void eliminarLibro(Long id) {
		repository.deleteById(id);
	}
	
	// --- NUEVOS MÉTODOS DE PAGINACIÓN ---

    @Override
    public Page<Libro> listarTodosLosLibros(Pageable pageable) {
        // Usamos el repositorio de libros, no de estudiantes
        return repository.findAll(pageable);
    }

    @Override
    public Page<Libro> buscarLibrosPorTitulo(String titulo, Pageable pageable) {
        // Asegúrate de que findByTitulo esté definido en tu LibroRepositorio
        return repository.findByTitulo(titulo, pageable);
    }

    @Override
    public Page<Libro> buscarLibrosContienenTitulo(String titulo, Pageable pageable) {
        // Asegúrate de que findByTituloContaining esté definido en tu LibroRepositorio
        return repository.findByTituloContaining(titulo, pageable);
    }
}