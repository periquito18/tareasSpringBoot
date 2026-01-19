package com.crud.jpa.servicio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import com.crud.jpa.entidad.Libro;

@Service
@Profile("memoria") //Esta clase SOLO se activa si el perfil "memoria" está activo
public class LibroServicioListImpl implements LibroServicio{
	
	private final List<Libro> listaLibros = new ArrayList<>();
	private Long cont_id = (long) 1;
	
	public LibroServicioListImpl() {
		agregarLibro(new Libro((long) 0, "Pan", "Alimentación"));
      	agregarLibro(new Libro((long) 0, "Leche", "Alimentación"));
      	agregarLibro(new Libro((long) 0,  "Café Molido", "Alimentación"));
      	agregarLibro(new Libro((long) 0,  "Auriculares", "Electrónica"));
    }
	
	@Override
	public List<Libro> obtenerLibros() {
		return listaLibros;
	}

    @Override
	public Libro obtenerLibroPorId(Long id) {
		return listaLibros.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
	}

    @Override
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
	public void eliminarLibro(Long id) {
		listaLibros.removeIf(l -> l.getId() == id);
	}
}
