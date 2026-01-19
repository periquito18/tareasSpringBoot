package com.crud.jpa.servicio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.crud.jpa.entidad.Libro;

/**
 * FAKE SERVICIO
 */
@Service
public class LibroServicioImpl implements LibroServicio{

	private final List<Libro> listaLibros = new ArrayList<>();
    private int cont_id = 1;
	
    public LibroServicioImpl() {
        agregarLibro(new Libro(0, "Pan", "Alimentación"));
        agregarLibro(new Libro(0, "Leche", "Alimentación"));
        agregarLibro(new Libro(0,  "Café Molido", "Alimentación"));
        agregarLibro(new Libro(0,  "Auriculares", "Electrónica"));
    }
    
	public List<Libro> obtenerLibros() {
		return listaLibros;
	}

	public Libro obtenerLibroPorId(int id) {
		return listaLibros.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
	}

	public void agregarLibro(Libro libro) {
		libro.setId(cont_id++);
		listaLibros.add(libro);
	}

	@Override
	public void actualizarLibro(Libro libro) {
		eliminarLibro(libro.getId());
		listaLibros.add(libro);
	}

	@Override
	public void eliminarLibro(int id) {
		listaLibros.removeIf(l -> l.getId() == id);
	}

}
