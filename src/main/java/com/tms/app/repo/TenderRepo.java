package com.tms.app.repo;

import com.tms.app.model.Tender;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface TenderRepo extends ReactiveCrudRepository<Tender, Integer> {
    Flux<Tender> findAllByCreatedBy(int tenderId);
}
