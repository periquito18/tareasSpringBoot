package com.crud.jpa.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexControlador {
	 @GetMapping("/")
	    public String index() {
	        return "redirect:/libros"; // Redirige automáticamente al entrar en localhost:9000
	    }
	 
	 /*  =====================
	    CONTROL DE ACCESO DENEGADO
	    =====================   */
	@GetMapping("/error/403")
	public String accesoDenegado() {
	    return "libros/error/403"; // Busca el archivo en templates/libros/error/403.html
	}
}
