package com.example.ais.controller;

import com.example.ais.model.AuctionRequest;
import com.example.ais.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/requests")
public class AuctionRequestController {

    private final RequestService requestService;

    public AuctionRequestController(RequestService requestService) {
        this.requestService = requestService;
    }

    @GetMapping
    public List<AuctionRequest> getAllRequests() {
        return requestService.getAll();
    }

    @PostMapping
    public AuctionRequest createRequest(@RequestBody AuctionRequest request) {
        return requestService.create(request.getTitle(), request.getBudget(), request.getDescription(), request.getCustomer().getId());
    }
}