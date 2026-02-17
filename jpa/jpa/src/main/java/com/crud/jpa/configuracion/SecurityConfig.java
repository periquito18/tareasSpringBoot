package com.crud.jpa.configuracion;

import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.crud.jpa.entidad.enumerados.Rol;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.headers(h -> h.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));

        http.authorizeHttpRequests(auth -> auth
            .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()
            .requestMatchers("/", "/saluda").permitAll()
            // Importante: Permitir la ruta del error si decides crearla
            .requestMatchers("/libros/error/403").permitAll() 
            
            .requestMatchers(PathRequest.toH2Console()).hasRole(Rol.ADMIN.name())
            .requestMatchers("/h2-console/**", "/h2/**").hasRole(Rol.ADMIN.name())
            
            // Escritura: ADMIN y MANAGER
            .requestMatchers("/libros/nuevo/**", "/libros/editar/**", "/libros/eliminar/**")
                .hasAnyRole(Rol.ADMIN.name(), Rol.MANAGER.name())
            
            // Lectura: Todos los roles
            .requestMatchers("/libros/**")
                .hasAnyRole(Rol.USUARIO.name(), Rol.MANAGER.name(), Rol.ADMIN.name())
            
            .anyRequest().authenticated()
        );

        http.csrf(csrf -> csrf
            .ignoringRequestMatchers(PathRequest.toH2Console())
            .ignoringRequestMatchers("/h2-console/**", "/h2/**")
        );

        http.formLogin(form -> form
            .defaultSuccessUrl("/libros", true)
            .permitAll()
        );

        http.logout(logout -> logout.permitAll());

        http.exceptionHandling(ex -> ex.accessDeniedPage("/libros/error/403"));

        return http.build();
    }
}