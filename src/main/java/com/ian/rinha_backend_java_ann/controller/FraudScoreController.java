package com.ian.rinha_backend_java_ann.controller;

import com.ian.rinha_backend_java_ann.dto.FraudScoreResponse;
import com.ian.rinha_backend_java_ann.dto.TransactionPayload;
import com.ian.rinha_backend_java_ann.service.SearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FraudScoreController {

    private final SearchService searchService;

    public FraudScoreController(SearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping("/fraud-score")
    public ResponseEntity<FraudScoreResponse> fraudScore(TransactionPayload payload) {
        return ResponseEntity.ok().body(searchService.teste(payload));
    }
}
