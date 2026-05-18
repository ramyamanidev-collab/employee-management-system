package com.example.emp.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	
	@Autowired
    private JwtUtil jwtUtil;

    @Autowired
    @Lazy
    private UserDetailsService userDetailsService;
    
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request)
            throws ServletException {

        return request.getServletPath().equals("/auth/login");
    }

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
        // Read Authorization header
		String authHeader = request.getHeader("Authorization");
		
		// If Authorization header is missing or does not start with "Bearer ",
        // skip JWT validation and continue to the next filter
		if(authHeader == null || !authHeader.startsWith("Bearer")) {
            filterChain.doFilter(request, response);
            return;
		}
		
        // Remove "Bearer " prefix and extract the JWT token
		String token = authHeader.substring(7);
		
        // Extract username from JWT token
		String userName = jwtUtil.extractUsername(token);
		
		if(userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			
            // Load user details using the extracted username
			UserDetails userDetails = userDetailsService.loadUserByUsername(userName);
			
            // Create authenticated user object with roles/authorities
			if(jwtUtil.validateToken(token, userName)) {
				UsernamePasswordAuthenticationToken authenticationToken  = new UsernamePasswordAuthenticationToken(
																			userDetails,
																			null, 
																			userDetails.getAuthorities());
				// Attach request details (IP address, session, etc.)
                authenticationToken.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request));
                
                // Store authenticated user in SecurityContextHolder
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);

			}
		}
		
		filterChain.doFilter(request, response);
		
	}

}
