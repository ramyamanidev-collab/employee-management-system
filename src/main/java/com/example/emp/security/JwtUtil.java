package com.example.emp.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	// Application private secret key used to sign and validate JWT tokens
    private static final String SECRET_KEY =
            "mySuperSecretKeyForJwtAuthentication123456789";

    // Token validity = 24 hours
    private static final long EXPIRATION_TIME =
            1000 * 60 * 60 * 24;

    // Generate JWT token using username
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) // username
                .setIssuedAt(new Date()) // current date and time
                .setExpiration(
                        new Date(System.currentTimeMillis()
                                + EXPIRATION_TIME)) // current time + 24 hours
                .signWith(
                        getSignKey(),
                        SignatureAlgorithm.HS256) // create digital signature
                .compact(); // generate final JWT token
    }

    // Extract username from JWT token
    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    // Validate token by checking username and expiry
    public boolean validateToken(String token, String username) {
        String extractedUsername = extractUsername(token);

        return extractedUsername.equals(username)
                && !isTokenExpired(token);
    }

    // Check whether token is expired
    public boolean isTokenExpired(String token) {
        return extractClaims(token)
                .getExpiration()
                .before(new Date());
    }

    // Parse JWT token, verify signature, and return all claims
    public Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Convert secret string into cryptographic signing key
    private Key getSignKey() {
        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes());
    }


}
