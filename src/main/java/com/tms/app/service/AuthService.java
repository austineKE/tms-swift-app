package com.tms.app.service;

import com.tms.app.config.GlobalConf;
import com.tms.app.config.JwtUtil;
import com.tms.app.dto.TokenRes;
import com.tms.app.dto.UserDto;
import com.tms.app.model.User;
import com.tms.app.repo.UserRepo;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AuthService {
    private final JwtUtil jwtUtil;
    private final GlobalConf globalConf;
    private final UserRepo userRepo;

    public AuthService(JwtUtil jwtUtil, GlobalConf globalConf, UserRepo userRepo) {
        this.jwtUtil = jwtUtil;
        this.globalConf = globalConf;
        this.userRepo = userRepo;
    }

    public Mono<TokenRes> login(String username, String rawPassword) {

        return userRepo.findByUsername(username)
                .switchIfEmpty(Mono.error(new RuntimeException("User not found")))
                .filter(user -> globalConf.passwordEncoder()
                        .matches(rawPassword, user.getPassword()))
                .switchIfEmpty(Mono.error(new RuntimeException("Invalid credentials")))
                .map(user -> {

                    String token = jwtUtil.generateToken(
                            user.getUsername(),
                            user.getRole(),
                            user.getId()
                    );

                    return buildTokenResponse(token, user.getUsername());
                });
    }

    public Mono<UserDto> register(User user) {

        return userRepo.findByUsername(user.getUsername())
                .flatMap(existingUser -> {
                    // ❌ User already exists
                    return Mono.just(
                            UserDto.builder()
                                    .responseCode("409")
                                    .responseMessage("User already exists")
                                    .build()
                    );
                })
                .switchIfEmpty(
                        Mono.defer(() -> {
                            // ✅ User does NOT exist → save
                            String encodedPassword = globalConf.passwordEncoder().encode(user.getPassword());
                            user.setPassword(encodedPassword);

                            return userRepo.save(user)
                                    .map(savedUser -> UserDto.builder()
                                            .responseCode("201")
                                            .responseMessage("User registered successfully")
                                            .build()
                                    );
                        })
                );
    }


    private TokenRes buildTokenResponse(String token, String user) {

        TokenRes res = new TokenRes();
        res.setToken(token);
        res.setUser(user);

        // example: 1 hour expiry (adjust based on your JWT config)
        res.setExpiresIn(String.valueOf(3600));

        return res;
    }
}
