package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.UserService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/user")
@Tag(name = "User Controller", description = "Operaciones relacionadas con usuarios")
public class UserController {
	
	@Autowired
	UserService userService;

    @GetMapping("/hello")
    public String helloUser() {
        return userService.getGreetings();
    }
    
}
