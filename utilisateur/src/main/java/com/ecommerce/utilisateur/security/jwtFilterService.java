package com.ecommerce.utilisateur.security;



import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.ecommerce.utilisateur.security.JwtUtilService;
import java.io.IOException;
import java.util.List;

@Component

public class jwtFilterService extends OncePerRequestFilter {
    @Autowired
    private JwtUtilService jwtUtilService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String path=request.getRequestURI();
        if (path.startsWith("/api/")){
            filterChain.doFilter(request,response);
            return;
        }
        if (path.startsWith("/auth/")){
            filterChain.doFilter(request,response);
            return;
        }
        final String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token manquant ou invalide");
            return;

        }
        String Token = authHeader.substring(7);
        try {
            Claims claims = jwtUtilService.extractAllClaims(Token);
            String role = claims.get("role", String.class);
            String service = claims.get("service", String.class);
            if (!"SERVICE_COMMANDE".equals(role)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("ce service nest pas autorisé");
            }
            SimpleGrantedAuthority authority=new SimpleGrantedAuthority("ROLE_"+role.toUpperCase());
            UsernamePasswordAuthenticationToken auth=new UsernamePasswordAuthenticationToken(service,null, List.of(authority));
            SecurityContextHolder.getContext().setAuthentication(auth);
            filterChain.doFilter(request,response);

        }catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token invalide");
        }






    }
}

