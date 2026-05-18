package com.example.emp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.emp.dto.LoginRequest;
import com.example.emp.dto.LoginResponse;
import com.example.emp.security.JwtUtil;


@RestController
@RequestMapping(
        value = "/auth",
        consumes = "application/json",
        produces = "application/json"
)
public class AuthController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
		
		System.out.println("Login request received: "
		        + loginRequest.getUsername()
		        + " / "
		        + loginRequest.getPassword());
		
		// Authenticate username and password
		Authentication authentication = authenticationManager.authenticate(
				                        new UsernamePasswordAuthenticationToken(
				                        		loginRequest.getUsername(), 
				                        		loginRequest.getPassword())
				                        );
		
		System.out.println("Authentication successful");
		
		// Get the authenticated username from Spring Security
	    String username = authentication.getName();
	    
	    // Generate JWT token
	    String token = jwtUtil.generateToken(username);
		
		// Return token in response
		return ResponseEntity.ok(new LoginResponse(token));
	}

}
