package com.tms.app.repo;

import com.tms.app.model.Bid;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface BidRepo extends ReactiveCrudRepository<Bid, Integer> {
    Flux<Bid> findAllByVendorId(Integer id);
}
