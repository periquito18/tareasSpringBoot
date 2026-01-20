package com.crud.jpa.entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "libros")
//@Data
public class Libro {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@NotBlank(message = "El título es obligatorio") // Validacion Java
	@Column(name = "titulo", nullable = false, length = 100) // Restriccion SQL
	private String titulo;
	
	@NotBlank(message = "El autor es obligatorio")
	@Column(name = "autor", nullable = false, length = 100)
	private String autor;

	public Libro() {
		super();
	}

	public Libro(Long id, String titulo, String autor) {
		super();
		this.id = id;
		this.titulo = titulo;
		this.autor = autor;
	}
	
	//Getters y Setters
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	
}
