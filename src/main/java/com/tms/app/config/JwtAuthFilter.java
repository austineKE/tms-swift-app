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

//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//
//        String authHeader = exchange.getRequest()
//                .getHeaders()
//                .getFirst(HttpHeaders.AUTHORIZATION);
//
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            return chain.filter(exchange); // no token → continue (will be 401 later if required)
//        }
//
//        String token = authHeader.substring(7);
//
//        if (!jwtUtil.isValid(token)) {
//            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse().setComplete();
//        }
//
//        // ✅ Extract user
//        String username = jwtUtil.extractUsername(token);
//        String role=jwtUtil.extractRole(token);
//        int userId=jwtUtil.extractUserId(token);
//
//        AuthUser principal = new AuthUser(username, userId);
//
//
//        // ✅ Convert role to authority
//        List<GrantedAuthority> authorities = List.of(
//                new SimpleGrantedAuthority("ROLE_" + role)
//        );
//        System.out.println("Authorities: " + authorities);
//
//        Authentication auth = new UsernamePasswordAuthenticationToken(
//                principal,
//                null,
//                authorities
//        );
//
//        // ✅ Set authentication in reactive context
//        return chain.filter(exchange)
//                .contextWrite(ReactiveSecurityContextHolder.withAuthentication(auth));
//    }
}
