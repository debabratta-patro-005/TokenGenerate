package com.springbootproject.tokengenerate.controller;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.SecretKey;
import java.util.Date;

@RestController
@RequestMapping("/api")
public class TokenController {

     private final SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS512);

    @GetMapping("/generate")
     public String generateToken(@RequestParam String username,@RequestParam String role) {

         String token = Jwts.builder()
                 .setSubject(username)
                 .claim("role",role)
                 .setIssuedAt(new Date())
                 .setExpiration(new Date(System.currentTimeMillis()+3600000))
                 .signWith(key)
                 .compact();

         return token;
     }
}
