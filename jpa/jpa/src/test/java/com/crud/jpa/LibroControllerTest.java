package com.crud.jpa;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class LibroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testListadoAccess() throws Exception {
        mockMvc.perform(get("/libros"))
               .andExpect(status().isOk())
               .andExpect(view().name("libros/lista"));  // ✅ Ruta completa
    }
    
    @Test
    void testFormularioNuevoLibro() throws Exception {
        mockMvc.perform(get("/libros/nuevo"))
               .andExpect(status().isOk())
               .andExpect(view().name("libros/formulario"));
    }
}
