package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public interface UserService {
    
	public Optional<User> findByEmail(String email);
	public String getGreetings();
	
	List<String> getRolesFromDB(String email);
	
}
