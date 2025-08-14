package com.example.demo.demoMongoDb;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.controller.AuthController;
import com.example.demo.controller.TodoController;
import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.model.Rol;
import com.example.demo.model.User;
import com.example.demo.repository.RolRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.token.JwtAuthFilter;
import com.example.demo.token.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;


@ExtendWith(SpringExtension.class)
@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false) // desactiva seguridad solo para el test
public class AuthControllerTest {
	
	
	@Autowired
    private MockMvc mockMvc;
	
	@MockBean
    private TodoController todoController;
	
	@MockBean
    private UserRepository userRepository;
	
	@MockBean
    private RolRepository rolRepository;
	
	@MockBean
    private PasswordEncoder passwordEncoder;
	
	@MockBean
    private JwtUtil jwtUtil;
	
	@MockBean
    private JwtAuthFilter jwtAuthFilter;
	
	
	
	@Test
	public void testRegisterUser() throws Exception {
		List<String> roles = new ArrayList<String>(); 
		roles.add("ROLE_USER");
		
		RegisterRequestDTO mockUser = new RegisterRequestDTO();
	    mockUser.setEmail("test@demo.com");
	    mockUser.setPassword("123456");
	    mockUser.setRoles(roles);
	    
	    Rol rol = new Rol("6869adb71c10cb3abef1db13", "ROLE_USER");
	    
	    when(rolRepository.findByNombre("ROLE_USER")).thenReturn(Optional.of(rol));
	    
	    

	    ObjectMapper mapper = new ObjectMapper();
	    String json = mapper.writeValueAsString(mockUser);

	    mockMvc.perform(post("/api/auth/register")
	           .contentType(MediaType.APPLICATION_JSON)
	           .content(json))
	           .andExpect(status().isOk())
	           .andExpect(content().string("Usuario registrado correctamente."));
	}


}
