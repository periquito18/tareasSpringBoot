package com.crud.jpa.controlador;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Maneja errores de búsqueda de usuarios
    @ExceptionHandler(UsernameNotFoundException.class)
    public String handleUserNotFound(UsernameNotFoundException ex, HttpServletRequest req, Model model) {
        model.addAttribute("codigo", 404);
        model.addAttribute("mensaje", ex.getMessage());
        return "libros/error/404"; 
    }

    // Maneja errores de lógica (ej: ID no encontrado en la DB)
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleBadRequest(IllegalArgumentException ex, HttpServletRequest req, Model model) {
        model.addAttribute("codigo", 400);
        model.addAttribute("mensaje", ex.getMessage());
        return "libros/error/generic";
    }

    // Maneja cualquier otro error inesperado (Error 500)
    @ExceptionHandler(Exception.class)
    public String handleGeneric(Exception ex, HttpServletRequest req, Model model) {
        model.addAttribute("codigo", 500);
        model.addAttribute("mensaje", "Ha ocurrido un error interno. Inténtalo de nuevo.");
        return "libros/error/500";
    }
}