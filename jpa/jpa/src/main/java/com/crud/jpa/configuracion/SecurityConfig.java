package com.crud.jpa.configuracion;

import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService users(PasswordEncoder passwordEncoder) {
        UserDetails user1 = User.builder()
                .username("user1")
                .password(passwordEncoder.encode("user1"))
                .roles("USER")
                .build();
        UserDetails admin1 = User.builder()
                .username("admin1")
                .password(passwordEncoder.encode("admin1"))
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(user1, admin1);
    }
    
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        // H2 console necesita permitir iframes
        http.headers(h -> h.frameOptions(f -> f.sameOrigin()));

        http.authorizeHttpRequests(auth -> auth
        	    // 1. Recursos públicos y estáticos (Primero)
        	    .requestMatchers("/", "/saluda", "/libros/error/403").permitAll()
        	    .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()

        	    // 2. Consola H2 (Solo ADMIN)
        	    .requestMatchers(PathRequest.toH2Console()).hasRole("ADMIN")
        	    .requestMatchers("/h2-console/**", "/h2/**").hasRole("ADMIN")

        	    // 3. ACCIONES ESPECÍFICAS DE ADMIN (Antes que el genérico de libros)
        	    // Esto bloqueará /libros/nuevo, /libros/editar/1, etc.
        	    .requestMatchers("/libros/nuevo/**", "/libros/editar/**", "/libros/eliminar/**").hasRole("ADMIN")

        	    // 4. ACCESO GENERAL A LIBROS (USER y ADMIN)
        	    // Al estar debajo, solo entrará aquí si no ha coincidido con las de arriba
        	    .requestMatchers("/libros", "/libros/**").hasAnyRole("USER", "ADMIN")
        	    
        	    .anyRequest().authenticated()
        	);

        // CSRF: desactivar solo para que funcione la consola de H2
        http.csrf(csrf -> csrf
            .ignoringRequestMatchers(PathRequest.toH2Console())
            .ignoringRequestMatchers("/h2-console/**", "/h2/**")
        );

        // Configuración del login
        http.formLogin(form -> form
            .defaultSuccessUrl("/libros", true)
            .permitAll()
        );

        // Configuración del logout
        http.logout(logout -> logout.permitAll());

        // Define la ruta personalizada a la que Spring redirigirá cuando falten permisos (Error 403)
        http.exceptionHandling(ex -> ex.accessDeniedPage("/libros/error/403"));

        return http.build();
    }
}
