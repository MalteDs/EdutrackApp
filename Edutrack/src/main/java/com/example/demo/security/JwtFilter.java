package com.example.demo.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import com.example.demo.services.impl.JwtServiceImpl;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtServiceImpl jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        
        String authHeader = request.getHeader("Authorization");
        String token = null;
        String userName = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            userName = jwtService.extractUserName(token);
            System.out.println("Token JWT encontrado: " + token);  
            System.out.println("Usuario extraído del token: " + userName); 
        } else {
            System.out.println("Authorization header is missing or does not start with Bearer "); 
        }

        if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // En lugar de buscar al usuario en la base de datos, usamos los detalles directamente del token
            UserDetails userDetails = new org.springframework.security.core.userdetails.User(userName, "", new ArrayList<>());
            
            // Validación del token usando `jwtService`
            if (jwtService.validateToken(token, userDetails)) {
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
                System.out.println("Token JWT validado correctamente");  
            } else {
                System.out.println("El token JWT no es válido");  
            }
        }

        filterChain.doFilter(request, response);
    }

}
