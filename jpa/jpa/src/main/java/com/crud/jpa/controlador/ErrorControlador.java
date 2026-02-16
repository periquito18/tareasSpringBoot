/* 
package com.crud.jpa.controlador;
 

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorControlador implements ErrorController {

    private static final Logger logger = LoggerFactory.getLogger(ErrorControlador.class);

    //@GetMapping("/error") // Más específico
    @RequestMapping("/error") // Más genérico
    public String handleError(HttpServletRequest request, Model model) {
    	
        // Obtener el código de estado (404, 500, etc.)
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        
        // Obtener la URL que causó el fallo
        Object uri = request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);
        
        // Obtener la excepción si existe
        Exception exception = (Exception) request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);

        String errorPage = "error/generic"; // Página por defecto
        String mensajeUsuario = "Ha ocurrido un error inesperado.";

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());

            // Registro en logs
            logger.error("ERROR DETECTADO - Código: {} | URL: {} | Mensaje: {}", 
                         statusCode, uri, (exception != null) ? exception.getMessage() : "N/A");

            if (statusCode == HttpStatus.NOT_FOUND.value()) {
                errorPage = "error/404";
                mensajeUsuario = "Lo sentimos, la página que buscas no existe.";
            } else if (statusCode == HttpStatus.FORBIDDEN.value()) { 
    			errorPage = "error/403";
    			mensajeUsuario = "No tienes permiso para acceder a este recurso.";
            } else if (statusCode == HttpStatus.INTERNAL_SERVER_ERROR.value()) {
                errorPage = "error/500";
                mensajeUsuario = "Error interno en el servidor. Lo estamos revisando.";
            }
            
            model.addAttribute("codigo", statusCode);
        }

        model.addAttribute("mensaje", mensajeUsuario);
        return errorPage;
    }
}
*/
