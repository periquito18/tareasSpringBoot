package com.crud.jpa.controlador;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.crud.jpa.entidad.Libro;
import com.crud.jpa.servicio.LibroServicio;

@Controller
@RequestMapping("/libros") //Ruta base de la entidad
public class LibroControlador {
	
	//@Autowired
	private final LibroServicio servicio;

    // Inyección por constructor de la implementación (LibroServicioImpl) --> Recomendado
	public LibroControlador(LibroServicio servicio) {
		this.servicio = servicio;
	 }
	
	/* RUTAS MVC */
	
	/*	=====================
	   	LISTADO LIBROS
	  	=====================	*/
	
	@GetMapping("/libros")
    public String listado(Model model) {
		model.addAttribute("libros", servicio.obtenerLibros());
        //List<Libro> productos = servicio.obtenerLibros();
        //model.addAttribute("listaProductos", productos);
        return "lista"; // Devuelve lista.html
    }

    @GetMapping("/libros/{id}")
    public String obtenerLibros(@PathVariable Long id, Model model) {
        Libro l = servicio.obtenerLibroPorId(id);
        model.addAttribute("libro", l);
        return "vista"; // Devuelve vista.html
    }

	/*	=====================
   		FORMULARIO DE ALTA
  		=====================	*/
    
    @GetMapping("/nuevo")
    public String formularioAlta(Model model) {
        model.addAttribute("libro", new Libro());
        return "formulario"; // Devuelve formulario.html
    }
	
	/*	=====================
   		CREACION LIBRO
  		=====================	*/
    
    @PostMapping
    public String crear(@ModelAttribute Libro libro) {
    	servicio.agregarLibro(libro);
        return "redirect:/libros"; // Devuelve lista.html
    }
	
	/*	=====================
   		EDICION LIBRO
  		=====================	*/
    
    @GetMapping("/{id}/editar")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Libro l = servicio.obtenerLibroPorId(id);
        model.addAttribute("libro", l);
        return "formulario"; // Reutilizamos el mismo formulario
    }
	
	/*	=====================
   		ACTUALIZACION LIBRO
  		=====================	*/
    
    // Nota: Los formularios HTML estándar solo soportan GET y POST. 
    // Por eso usamos el ID en el cuerpo o la URL vía POST.
    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute Libro libro) {
        libro.setId(id); // Aseguramos que se actualice el registro correcto
        servicio.agregarLibro(libro);
        return "redirect:/libros"; //
    }
	
	/*	=====================
		ELIMINACION LIBRO
		=====================	*/
    
    @PostMapping("/{id}/borrar")
    public String borrar(@PathVariable Long id) {
        servicio.eliminarLibro(id);
        return "redirect:/libros"; //
    }
}