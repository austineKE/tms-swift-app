package com.tms.app.service.impl;

import com.tms.app.config.GlobalConf;
import com.tms.app.model.Bid;
import com.tms.app.model.Evaluation;
import com.tms.app.model.Tender;
import com.tms.app.model.User;
import com.tms.app.repo.BidRepo;
import com.tms.app.repo.EvaluationRepo;
import com.tms.app.repo.TenderRepo;
import com.tms.app.repo.UserRepo;
import com.tms.app.service.AppService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class AppServiceImpl implements AppService {

    private final UserRepo userRepo;
    private final TenderRepo tenderRepo;
    private final BidRepo bidRepo;
    private final EvaluationRepo evaluationRepo;
    private final GlobalConf globalConf;

    public AppServiceImpl(UserRepo userRepo, TenderRepo tenderRepo, BidRepo bidRepo, EvaluationRepo evaluationRepo, GlobalConf globalConf) {
        this.userRepo = userRepo;
        this.tenderRepo = tenderRepo;
        this.bidRepo = bidRepo;
        this.evaluationRepo = evaluationRepo;
        this.globalConf = globalConf;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Flux<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public Mono<User> getUserByUsername(String username) {
        return userRepo.findByUsername(username);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Mono<Tender> createTender(Tender tender) {
        return tenderRepo.save(tender);
    }

    @Override
    public Flux<Tender> getAllTenders() {
        return tenderRepo.findAll();
    }

    @Override
    public Flux<Tender> getTenderById() {

        return globalConf.getCurrentUser()
                .flatMapMany(user ->
                        tenderRepo.findAllByCreatedBy(user.getUserId())
                )
                .switchIfEmpty(Mono.error(new RuntimeException("Unauthorized")));
    }

    @Override
    public Mono<Bid> createBid(Bid bid) {
        return bidRepo.save(bid);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Flux<Bid> getAllBids() {
        return bidRepo.findAll();
    }

    @Override
    public Flux<Bid> getBidById() {
        return globalConf.getCurrentUser()
                .flatMapMany(user ->
                        bidRepo.findAllByVendorId(user.getUserId())
                )
                .switchIfEmpty(Mono.error(new RuntimeException("Unauthorized")));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Mono<Evaluation> createEvaluation(Evaluation evaluation) {
        return evaluationRepo.save(evaluation);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Flux<Evaluation> getAllEvaluations() {
        return evaluationRepo.findAll();
    }

    @Override
    public Mono<Evaluation> getEvaluationByBidId(int bidId) {
        return globalConf.getCurrentUser()
                .flatMap(user ->
                        evaluationRepo.getEvaluationByBidId(bidId)
                )
                .switchIfEmpty(Mono.error(new RuntimeException("Unauthorized")));
    }
}
