package com.example.demo.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.model.Rol;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;

@Service
public class UserServiceImpl implements UserService{

    
	private final UserRepository userRepository;
    
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public String getGreetings() {
    	System.out.println("service layer");
    	return "Hola, usuario con rol USER";
    }
    
    public List<String> getRolesFromDB(String email) {
    	Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            List<Rol> roles = user.getRoles(); 
            return roles.stream()
                    .map(Rol::getNombre)
                    .collect(Collectors.toList());
        }

        return Collections.emptyList();
    }
}
