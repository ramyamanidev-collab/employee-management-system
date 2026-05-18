package com.example.emp.dto;

public class LoginResponse {
	
	private String token;

	public LoginResponse() {
		super();
	}
	
	public LoginResponse(String token) {
        this.token = token;
    }

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
	
	

}
