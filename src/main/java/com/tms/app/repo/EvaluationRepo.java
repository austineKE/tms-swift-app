package com.tms.app.repo;

import com.tms.app.model.Evaluation;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface EvaluationRepo extends ReactiveCrudRepository<Evaluation, Integer> {
    Mono<Evaluation> getEvaluationByBidId(int evaluationId);
}
