package com.tms.app.config;

import com.tms.app.dto.AuthUser;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class JwtAuthFilter implements ReactiveAuthenticationManager {

    private final JwtUtil jwtUtil;

    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        String token = authentication.getCredentials().toString();
        try {
            String username = jwtUtil.extractUsername(token);
            String role=jwtUtil.extractRole(token);
            int userId=jwtUtil.extractUserId(token);

            AuthUser principal = new AuthUser(username, userId, List.of(role));
            List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + role)
            );

            return Mono.just(new UsernamePasswordAuthenticationToken(principal, null, authorities));
        } catch (Exception e) {
            return Mono.empty();
        }
    }
}
