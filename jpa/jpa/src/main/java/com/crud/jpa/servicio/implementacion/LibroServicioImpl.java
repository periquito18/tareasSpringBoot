package com.crud.jpa.servicio.implementacion;

import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.crud.jpa.entidad.Libro;
import com.crud.jpa.repositorio.LibroRepositorio;
import com.crud.jpa.servicio.LibroServicio;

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
	
	@Override
	public Page<Libro> obtenerLibrosPagina(Pageable pageable) {
	    return repository.findAll(pageable);
	}
}