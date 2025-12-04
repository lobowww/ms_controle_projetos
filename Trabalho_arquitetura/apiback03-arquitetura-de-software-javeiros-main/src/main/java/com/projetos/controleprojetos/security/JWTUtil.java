package com.projetos.controleprojetos.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;

@Component
public class JWTUtil {

    @Value("${jwt.secret}") // Vamos configurar isso no application.properties
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    public String generateToken(String email) {
        return JWT.create()
                .withSubject(email)
                .withExpiresAt(new Date(System.currentTimeMillis() + expiration))
                .sign(Algorithm.HMAC512(secret));
    }

    public boolean tokenValido(String token) {
        try {
            // Tenta decodificar o token com a nossa chave secreta
            JWT.require(Algorithm.HMAC512(secret)).build().verify(token);
            return true;
        } catch (JWTVerificationException e) {
            return false;
        }
    }

    public String getUsername(String token) {
        try {
            return JWT.require(Algorithm.HMAC512(secret)).build().verify(token).getSubject();
        } catch (JWTVerificationException e) {
            return null;
        }
    }
}