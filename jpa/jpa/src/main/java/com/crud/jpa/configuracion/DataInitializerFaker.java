package com.crud.jpa.configuracion;

import java.util.logging.Logger;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.crud.jpa.entidad.Libro;
import com.crud.jpa.entidad.Usuario;
import com.crud.jpa.entidad.enumerados.Rol;
import com.crud.jpa.repositorio.LibroRepositorio;
import com.crud.jpa.repositorio.UsuarioRepositorio;
import com.github.javafaker.Faker;

@Configuration
@Profile("jpa") 
public class DataInitializerFaker {
	
	private static final Logger logger = Logger.getLogger(DataInitializerFaker.class.getName());
	
    @Bean
    CommandLineRunner initDatabase(LibroRepositorio libroRepo, 
                                   UsuarioRepositorio usuarioRepo, 
                                   PasswordEncoder encoder) {
        return args -> {
            Faker faker = new Faker();
            
            // 1. INICIALIZAR LIBROS (Paginación: creamos 50)
            if (libroRepo.count() == 0) {
                logger.info("Generando libros con Faker...");
                for (int i = 0; i < 50; i++) {
                    Libro l = new Libro();
                    l.setTitulo(faker.book().title());
                    l.setAutor(faker.book().author());
                    libroRepo.save(l);
                }
            }

            // 2. INICIALIZAR USUARIOS (Solo si no existen)
            if (usuarioRepo.count() == 0) {
                logger.info("Generando usuarios de prueba...");
                
                crearUser(usuarioRepo, encoder, "admin", "admin123", Rol.ADMIN);
                crearUser(usuarioRepo, encoder, "manager", "manager123", Rol.MANAGER);
                crearUser(usuarioRepo, encoder, "user", "user123", Rol.USUARIO);
                
                logger.info("Usuarios creados: admin, manager, user");
            }
        };
    }

    private void crearUser(UsuarioRepositorio repo, PasswordEncoder encoder, 
                           String nombre, String pass, Rol rol) {
        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setContrasena(encoder.encode(pass)); // IMPORTANTE: Encriptar
        u.setRol(rol);
        repo.save(u);
    }
}
