package com.tms.app.service;

import com.tms.app.dto.UserDto;
import com.tms.app.model.Bid;
import com.tms.app.model.Evaluation;
import com.tms.app.model.Tender;
import com.tms.app.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AppService {
//    Mono<UserDto> createUser(User user);

    Flux<User> getAllUsers();

    Mono<Tender> createTender(Tender tender);

    Flux<Tender> getAllTenders();

    Flux<Tender> getTenderById();

    Mono<Bid> createBid(Bid bid);

    Flux<Bid> getAllBids();

    Flux<Bid> getBidById();

    Mono<Evaluation> createEvaluation(Evaluation evaluation);

    Flux<Evaluation> getAllEvaluations();

    Mono<Evaluation> getEvaluationByBidId(int userId);
}
