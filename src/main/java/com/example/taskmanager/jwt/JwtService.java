package com.example.taskmanager.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

    // private final String secret_key=;
    //crete key using java library
   // Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
   // public JwtService() {
    //    System.out.println("JWT KEY = " + key);
   //
    // }

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private Key key;


    @PostConstruct
    public void init() {
        byte[] decoded = Base64.getDecoder().decode(secret);
        key = Keys.hmacShaKeyFor(decoded);
    }


    public String generateToken(String email) {

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith( key)
                .compact();

    }

    public String extractEmail(String token) {
        return Jwts.parser()
                .setSigningKey(key)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean isTokenValid(String token, String email) {


    String extracted = extractEmail(token);
 return extracted.equals(email) && !isTokenExpired(token);

}
public boolean isTokenExpired(String token){
        Date exp= Jwts.parser()
                .setSigningKey(key)
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return exp.before(new Date());
}

}
