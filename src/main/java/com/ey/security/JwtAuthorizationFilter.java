package com.ey.security;
 
import com.ey.security.CustomUserDetailsService;
import com.ey.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
 
import java.io.IOException;
import java.util.Collections;
 
@Component
public class JwtAuthorizationFilter extends OncePerRequestFilter {
 
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;
 
    @Autowired
    public JwtAuthorizationFilter(JwtUtil jwtUtil, CustomUserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }
 
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        String token = null;
        String username = null;
 
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            try {
                username = jwtUtil.extractUsername(token);
            } catch (Exception e) {
                System.out.println("JWT validation failed: " + e.getMessage());
            }
        }
 
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
 
            if (jwtUtil.validateToken(token, userDetails)) {
                
                String roleFromToken = jwtUtil.extractRole(token); 
 
                
                System.out.println("Extracted role from token: " + roleFromToken);
 
            
                GrantedAuthority authority = new SimpleGrantedAuthority(roleFromToken);
                System.out.println("Authority used for authentication: " + authority.getAuthority());
 
                
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, Collections.singleton(authority)
                );
 
                authToken.setDetails(new org.springframework.security.web.authentication.WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
 
                
                System.out.println("Authenticated authorities in context: " +
                        SecurityContextHolder.getContext().getAuthentication().getAuthorities());
            }
        }
 
        filterChain.doFilter(request, response);
    }
}
 