package com.example.demo.controller;

import java.util.Collections;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.dto.TodoDTO;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.model.RefreshToken;
import com.example.demo.model.Rol;
import com.example.demo.model.User;
import com.example.demo.repository.RefreshTokenRepository;
import com.example.demo.repository.RolRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import com.example.demo.token.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final TodoController todoController;

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    
    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    AuthController(TodoController todoController) {
        this.todoController = todoController;
    }

    @CrossOrigin(origins = "http://localhost:4200")
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserRequestDTO request) {
		Optional<User> usuario = userRepository.findByEmailAndPassword(
				request.getEmail(), request.getPassword());

	    if (usuario.isPresent()) {
	    	String token = jwtUtil.generateToken(usuario.get().getEmail(), usuario.get().getRoles().stream()
	    	        .map(Rol::getNombre)
	    	        .collect(Collectors.toList()));
	    	
	    	String refreshToken = jwtUtil.generateRefreshToken(usuario.get().getEmail());

	    	RefreshToken refToken = new RefreshToken();
	    	refToken.setToken(refreshToken);
	    	refToken.setUserEmail(usuario.get().getEmail());
	    	refToken.setExpiryDate(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24 * 7));
	    	refreshTokenRepository.save(refToken);
	    	
	    	System.out.println("TOKEN:: " + token);
	    	return ResponseEntity.ok(Map.of(
	    	        "accessToken", token,
	    	        "refreshToken", refToken.getToken()
	    	    ));
	    } else {
	        return ResponseEntity.status(401).body("Credenciales inválidas");
	    }
	}
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequestDTO request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("El usuario ya existe.");
        }

        List<Rol> roles = request.getRoles().stream()
                .map(nombre -> rolRepository.findByNombre(nombre)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + nombre)))
                .collect(Collectors.toList());
        System.out.println(roles);

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(roles);

        userRepository.save(user);

        return ResponseEntity.ok("Usuario registrado correctamente.");
    }
    
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody Map<String, String> request) {
        String refreshToken = request.get("refreshToken");

        RefreshToken tokenDoc = refreshTokenRepository.findByToken(refreshToken)
            .orElseThrow(() -> new RuntimeException("Refresh token inválido"));

        if (tokenDoc.getExpiryDate().before(new java.util.Date())) {
            refreshTokenRepository.delete(tokenDoc);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token expirado");
        }
        
        List<String> roles = userService.getRolesFromDB(tokenDoc.getUserEmail());

        String newAccessToken = jwtUtil.generateToken(tokenDoc.getUserEmail(), roles);

        return ResponseEntity.ok(Map.of(
            "accessToken", newAccessToken
        ));
    }

}

