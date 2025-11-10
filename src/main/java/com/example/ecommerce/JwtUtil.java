package com.example.ecommerce;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;
import  io.jsonwebtoken.security.Keys;
import  io.jsonwebtoken.Jwts.*;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    private final String secret="yourSuperSecretKeyThatShouldBeLongAndComplex";
    private  final  long expire=1000*60*60;
    private Key  getSecurityKey(){
        return  Keys.hmacShaKeyFor(secret.getBytes());
    }
    public String generateToken(String username){
        return Jwts.builder().setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+expire))
                .signWith(getSecurityKey(), SignatureAlgorithm.ES256).compact();
    }
//    public  String extractusername(String tocken){
//        return Jwts.parserBuilder
//    }
}
