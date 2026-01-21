package com.crud.jpa.configuracion;

import java.util.logging.Logger;  //Logger de Java estándar
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.crud.jpa.entidad.Libro;
import com.crud.jpa.repositorio.LibroRepositorio;
import com.github.javafaker.Faker;

@Configuration
@Profile("jpa") // Solo se ejecuta si usas la base de datos
public class DataInitializerFaker {
	
	private static final Logger logger = Logger.getLogger(DataInitializerFaker.class.getName());
	
	@Bean
    CommandLineRunner initDatabase(LibroRepositorio repositorio) {
        return args -> {
            Faker faker = new Faker();
            logger.info("Inicializando base de datos con libros de prueba...");
            
            for (int i = 0; i < 10; i++) {
                Libro l = new Libro();
                l.setTitulo(faker.book().title());
                l.setAutor(faker.book().author());
                repositorio.save(l);
            }
            
            logger.info("Se han creado 10 libros de prueba");
        };
    }
	
}
