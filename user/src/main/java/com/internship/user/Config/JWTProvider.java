package com.internship.user.Config;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.*;

public class JWTProvider{
    private static final SecretKey key = Keys.hmacShaKeyFor(Constants.SECRET_KEY.getBytes());

    public static String generateToken(Authentication auth){

        String role = auth.getAuthorities().stream()
                          .findFirst()
                          .map(GrantedAuthority::getAuthority)
                          .map(r -> r.replace("ROLE_", "")) // Remove "ROLE_" prefix
                          .orElse("USER"); // fallback

        return Jwts.builder()
            .setIssuer("Sarthak")
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 1 day
            .claim("email", auth.getName())
            .claim("role", role)
            .signWith(key)
            .compact();
    }

    public static String getEmailFromJWTToken(String jwt){
        jwt = jwt.substring(7); // remove "Bearer "
        Claims claims = Jwts.parserBuilder()
            .setSigningKey(key)
            .build()
            .parseClaimsJws(jwt)
            .getBody();

        return String.valueOf(claims.get("email"));
    }

    public static String getRoleFromJWTToken(String jwt){
    jwt = jwt.substring(7); // remove "Bearer "
    Claims claims = Jwts.parserBuilder()
        .setSigningKey(key)
        .build()
        .parseClaimsJws(jwt)
        .getBody();

    return String.valueOf(claims.get("role"));
}
}
