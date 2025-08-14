package com.example.demo.demoMongoDb;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.controller.UserController;
import com.example.demo.service.UserService;
import com.example.demo.token.JwtAuthFilter;
import com.example.demo.token.JwtUtil;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@ExtendWith(SpringExtension.class)
@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false) // desactiva seguridad solo para el test
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private JwtAuthFilter jwtAuthFilter;
    
    @MockBean
    private JwtUtil jwtUtil;
    
    @MockBean
    private UserService userService;

    @Test
    void testSayHello() throws Exception {
    	when(userService.getGreetings()).thenReturn("Hola, usuario con rol USER");
    	
        mockMvc.perform(get("/api/user/hello"))
               .andExpect(status().isOk())
               .andExpect(content().string("Hola, usuario con rol USER"));
    }
    
    @Test
    public void testSayHello_shouldReturnError_whenServiceFails() throws Exception {
        when(userService.getGreetings()).thenThrow(new RuntimeException("Error interno del servicio"));

        mockMvc.perform(get("/api/user/hello"))
               .andExpect(status().isInternalServerError());
    }
}
