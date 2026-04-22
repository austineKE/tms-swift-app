package com.tms.app.controller;

import com.tms.app.model.Bid;
import com.tms.app.model.Evaluation;
import com.tms.app.model.Tender;
import com.tms.app.model.User;
import com.tms.app.service.AppService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
public class RequestController {

    private final AppService appService;

    public RequestController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping("/users")
    private ResponseEntity<Flux<User>> getUsers() {
        return ResponseEntity.ok(appService.getAllUsers());
    }

    @GetMapping("/user/{username}")
    private ResponseEntity<Mono<User>> getUserByUsername(@PathVariable String username) {
        return ResponseEntity.ok(appService.getUserByUsername(username));
    }

    @PostMapping("/create/tender")
    private ResponseEntity<Mono<Tender>> createTender(@RequestBody Tender tender) {
        return ResponseEntity.ok(appService.createTender(tender));
    }

    @GetMapping("/tenders")
    private ResponseEntity<Flux<Tender>> getTenders() {
        return ResponseEntity.ok(appService.getAllTenders());
    }

    @PostMapping("/create/bid")
    private ResponseEntity<Mono<Bid>> createBid(@RequestBody Bid bid) {
        return ResponseEntity.ok(appService.createBid(bid));
    }

    @GetMapping("/bids")
    private ResponseEntity<Flux<Bid>> getBidByUser() {
        return ResponseEntity.ok(appService.getAllBids());
    }

    @PostMapping("/create/valuation")
    private ResponseEntity<Mono<Evaluation>> createBid(@RequestBody Evaluation evaluation) {
        return ResponseEntity.ok(appService.createEvaluation(evaluation));
    }

    @GetMapping("/valuations")
    private ResponseEntity<Flux<Evaluation>> getEvaluations() {
        return ResponseEntity.ok(appService.getAllEvaluations());
    }

    //Request information related to a given user
    @GetMapping("/tender")
    private ResponseEntity<Flux<Tender>> getTendersByUser() {
        return ResponseEntity.ok(appService.getTenderById());
    }

    @GetMapping("/bid")
    private ResponseEntity<Flux<Bid>> getBids() {
        return ResponseEntity.ok(appService.getBidById());
    }

    @GetMapping("/valuation/{bidId}")
    private ResponseEntity<Mono<Evaluation>> getEvaluations(@PathVariable("bidId") int bidId) {
        return ResponseEntity.ok(appService.getEvaluationByBidId(bidId));
    }
}
