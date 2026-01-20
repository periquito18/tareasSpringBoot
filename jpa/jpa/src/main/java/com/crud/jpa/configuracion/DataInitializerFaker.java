package com.crud.jpa.configuracion;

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
	
	@Bean
    CommandLineRunner initDatabase(LibroRepositorio repositorio) {
        return args -> {
            Faker faker = new Faker();
            for (int i = 0; i < 10; i++) {
                Libro l = new Libro();
                l.setTitulo(faker.book().title());
                l.setAutor(faker.book().author());
                repositorio.save(l);
            }
        };
    }
	
}
