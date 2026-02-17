package com.crud.jpa.servicio.implementacion;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.crud.jpa.entidad.Usuario;
import com.crud.jpa.repositorio.UsuarioRepositorio;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepositorio usuarioRepositorio;

    // Inyección por constructor
    public UserDetailsServiceImpl(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // Buscamos en la base de datos usando el repositorio
    	Usuario usuario = usuarioRepositorio.findByNombre(username);

        if (usuario == null) {
          throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }

        // Convertimos la entidad Usuario en un UserDetails que Spring entienda
        return User.withUsername(usuario.getNombre())
            .password(usuario.getContrasena()) // Importante: la pass en BBDD debe ser BCrypt
            .roles(usuario.getRol().name())    // name() devuelve "ADMIN", "USER" o "MANAGER"
            .build();
    }
}