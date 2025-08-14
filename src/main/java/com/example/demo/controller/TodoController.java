package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.TodoDTO;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class TodoController {

	@Autowired
	private UserRepository todoRepo;
	
	@CrossOrigin(origins = "http://localhost:4200")
	@GetMapping("/todos")
	public ResponseEntity<?> getAllTodos(){
		List<User> todos = todoRepo.findAll();
		
		if(todos.size()>0) {
			return new ResponseEntity<List<User>>(todos, HttpStatus.OK);			
		} else {
			return new ResponseEntity<>("No todos available", HttpStatus.NOT_FOUND);
		}
	}
	
	@PostMapping("/todos")
	public ResponseEntity<?> createTodo(@RequestBody User todo){
		try {
			todoRepo.save(todo);
			return new ResponseEntity<User>(todo, HttpStatus.OK); 
		}catch(Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR); 
		}
		
	}
	
	
	
}
