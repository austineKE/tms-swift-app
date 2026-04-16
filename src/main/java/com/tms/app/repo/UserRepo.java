package com.tms.app.repo;

import com.tms.app.model.User;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface UserRepo  extends ReactiveCrudRepository<User, Integer> {
    Mono<User> findByUsername(String username);
}
