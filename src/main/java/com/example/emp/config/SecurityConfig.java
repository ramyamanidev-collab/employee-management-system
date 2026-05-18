package com.example.emp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.emp.security.JwtAuthenticationFilter;


@Configuration
public class SecurityConfig {
	
	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	
	   // Security rules for all incoming HTTP requests
       @Bean
	   public SecurityFilterChain securityFilterChain(HttpSecurity http)
	            throws Exception {

	        http
	            // Disable CSRF for REST APIs
	            .csrf(csrf -> csrf.disable())

	            // Authorization rules
	            .authorizeHttpRequests(auth -> auth
	                // Allow login API without authentication
	                .requestMatchers("/auth/login").permitAll()

	                // All other APIs require authentication
	                .anyRequest().authenticated()
	            )

	         // Execute our custom JWT filter before Spring's
	            // UsernamePasswordAuthenticationFilter
	            .addFilterBefore(
	                    jwtAuthenticationFilter,
	                    UsernamePasswordAuthenticationFilter.class)
	        
	            .httpBasic(Customizer.withDefaults());
	        
	        return http.build();
	    }
       
    // Creates in-memory users
       @Bean
       public UserDetailsManager userDetailsService() {

           UserDetails admin = User.builder()
                   .username("admin")
                   .password("{noop}admin123")
                   .roles("ADMIN")
                   .build();

           UserDetails user = User.builder()
                   .username("user")
                   .password("{noop}user123")
                   .roles("USER")
                   .build();

           return new InMemoryUserDetailsManager(admin, user);
       }
       
    // Password encoder using BCrypt
//       @Bean
//       public PasswordEncoder passwordEncoder() {
//           return new BCryptPasswordEncoder();
//       }
       
       // Expose AuthenticationManager as a Spring Bean
       @Bean
       public AuthenticationManager authenticationManager(
               AuthenticationConfiguration authenticationConfiguration)
               throws Exception {

           return authenticationConfiguration
                   .getAuthenticationManager();
       }

}
