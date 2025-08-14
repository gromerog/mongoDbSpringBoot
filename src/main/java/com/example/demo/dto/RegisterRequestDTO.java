package com.example.demo.dto;

import java.util.List;

public class RegisterRequestDTO {

	private String email;
    private String password;
    private List<String> roles; // Ej: ["ROLE_USER", "ROLE_ADMIN"]
    
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public List<String> getRoles() {
		return roles;
	}
	public void setRoles(List<String> roles) {
		this.roles = roles;
	}
    
    
}
