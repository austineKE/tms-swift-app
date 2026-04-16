package com.tms.app.service;

import com.tms.app.config.GlobalConf;
import com.tms.app.config.JwtUtil;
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

    public Mono<String> login(String username, String rawPassword) {

        return userRepo.findByUsername(username)
                .switchIfEmpty(Mono.error(new RuntimeException("User not found")))
                .flatMap(user -> {

                    if (globalConf.passwordEncoder().matches(rawPassword, user.getPassword())) {
                        return Mono.just(jwtUtil.generateToken(username, user.getRole(), user.getId()));
                    }

                    return Mono.just("Invalid credentials");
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
}
