package com.crud.jpa.controlador;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.crud.jpa.entidad.Libro;
import com.crud.jpa.servicio.LibroServicio;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/libros") //Ruta base de la entidad
public class LibroControlador {
	
	//@Autowired
	private final LibroServicio servicio;

    // Inyección por constructor de la implementación (LibroServicioImpl) --> Recomendado
	public LibroControlador(LibroServicio servicio) {
		this.servicio = servicio;
	 }
	
	/*
	 * IMPORTANTE: Este método responde a http://localhost:9000/libros
       Si entras a la raíz /, dará el error 404 a menos que se cree un IndexController.
	 */
	
	/* RUTAS MVC */
	
	/*	=====================
	   	LISTADO LIBROS
	  	=====================	*/
	
	//@GetMapping("/libros")
	@GetMapping
	public String listado(Model model, @PageableDefault(size = 10) Pageable pageable) {
	    Page<Libro> paginaLibros = servicio.obtenerLibrosPagina(pageable);
	    
	    model.addAttribute("libros", paginaLibros.getContent()); // Los datos de la tabla
	    model.addAttribute("pagina", paginaLibros);              // Los metadatos (total, actual, etc.)
	    return "libros/lista";
	}
	/*
	@GetMapping
    public String listado(Model model) {
		model.addAttribute("libros", servicio.obtenerLibros());
        //List<Libro> productos = servicio.obtenerLibros();
        //model.addAttribute("listaProductos", productos);
        return "libros/lista"; // Devuelve lista.html
    }
    */

    //@GetMapping("/libros/{id}")
	@GetMapping("/{id}")
    public String obtenerLibros(@PathVariable Long id, Model model) {
        Libro l = servicio.obtenerLibroPorId(id);
        model.addAttribute("libro", l);
        return "libros/vista"; // Devuelve vista.html
    }

	/*	=====================
   		FORMULARIO DE ALTA
  		=====================	*/
    
    @GetMapping("/nuevo")
    public String formularioAlta(Model model) {
        model.addAttribute("libro", new Libro());
        return "libros/formulario"; // Devuelve formulario.html
    }
	
	/*	=====================
   		CREACION LIBRO
  		=====================	*/
    
    /**
     * 	@PostMapping
     * 	public String crear(@ModelAttribute Libro libro) {
     * 		servicio.agregarLibro(libro);
     * 		return "redirect:/libros"; // Devuelve lista.html
     * 	}
     * 
     */
    
    @PostMapping("/nuevo")
    public String crear(@Valid @ModelAttribute Libro libro, BindingResult result, RedirectAttributes flash) {
        
        // 1. Si hay errores de validación (ej: título vacío), vuelve al formulario
        if (result.hasErrors()) {
            return "libros/formulario"; // Asegúrate de que la ruta coincida con tu carpeta
        }
        
        // 2. Si no hay errores, guarda el libro
        servicio.agregarLibro(libro);
        
        // 3. Crea un mensaje temporal que "sobrevive" a la redirección
        flash.addFlashAttribute("mensaje", "¡Libro creado con éxito!");
        
        // 4. Redirige al listado
        return "redirect:/libros"; 
    }
	
	/*	=====================
   		EDICION LIBRO
  		=====================	*/
    
    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Libro l = servicio.obtenerLibroPorId(id);
        model.addAttribute("libro", l);
        return "libros/formulario"; // Reutilizamos el mismo formulario
    }
	
	/*	=====================
   		ACTUALIZACION LIBRO
  		=====================	*/
    
    // Nota: Los formularios HTML estándar solo soportan GET y POST. 
    // Por eso usamos el ID en el cuerpo o la URL vía POST.
    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute Libro libro) {
        libro.setId(id); // Aseguramos que se actualice el registro correcto
        servicio.actualizarLibro(libro);
        return "redirect:/libros"; //
    }
	
	/*	=====================
		ELIMINACION LIBRO
		=====================	*/
    
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        servicio.eliminarLibro(id);
        return "redirect:/libros"; //
    }
}