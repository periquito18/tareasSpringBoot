package com.crud.jpa.servicio.implementacion;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.crud.jpa.entidad.Libro;
import com.crud.jpa.servicio.LibroServicio;

@Service
@Profile("memoria") //Esta clase SOLO se activa si el perfil "memoria" está activo
public class LibroServicioListImpl implements LibroServicio{
	
	private final List<Libro> listaLibros = new ArrayList<>();
	private Long cont_id = (long) 1;
	
	public LibroServicioListImpl() {
	    agregarLibro(new Libro(0L, "El Quijote", "Miguel de Cervantes"));
	    agregarLibro(new Libro(0L, "Cien Años de Soledad", "Gabriel García Márquez"));
	    agregarLibro(new Libro(0L, "1984", "George Orwell"));
	    agregarLibro(new Libro(0L, "El Principito", "Antoine de Saint-Exupéry"));
	}
	
	@Override
	public List<Libro> obtenerLibros() {
		return listaLibros;
	}

    @Override
	public Libro obtenerLibroPorId(Long id) {
		return listaLibros.stream().filter(l -> l.getId().equals(id)).findFirst().orElse(null);
	}

    @Override
	public void agregarLibro(Libro libro) {
		libro.setId(cont_id++);
		listaLibros.add(libro);
	}
	
	@Override
	public void actualizarLibro(Libro libro) {
	    for (int i = 0; i < listaLibros.size(); i++) {
	        if (listaLibros.get(i).getId().equals(libro.getId())) {
	            listaLibros.set(i, libro);  //Actualiza en la misma posición
	            return;
	        }
	    }
	}
	
	/*
	@Override
	public void actualizarLibro(Libro libro) {
		//eliminarLibro(libro.getId());
		listaLibros.add(libro);
	}
	*/

	@Override
	public void eliminarLibro(Long id) {
		listaLibros.removeIf(l -> l.getId().equals(id));
	}
	
	  @Override
	    public Page<Libro> obtenerLibrosPagina(Pageable pageable) {
	        int start = (int) pageable.getOffset();
	        int end = Math.min((start + pageable.getPageSize()), listaLibros.size());
	        
	        // Si el inicio es mayor que el tamaño de la lista, devolvemos página vacía
	        if (start > listaLibros.size()) {
	            return new PageImpl<>(new ArrayList<>(), pageable, listaLibros.size());
	        }
	        
	        return new PageImpl<>(listaLibros.subList(start, end), pageable, listaLibros.size());
	    }
}
