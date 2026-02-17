package com.crud.jpa.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.jpa.entidad.Usuario;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Long>{
	Usuario findByNombre(String username);
}
