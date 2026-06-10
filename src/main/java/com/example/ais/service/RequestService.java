package com.example.ais.service;

import com.example.ais.model.AuctionRequest;
import com.example.ais.model.User;
import com.example.ais.model.RequestStatus;
import com.example.ais.repository.AuctionRequestRepository;
import com.example.ais.repository.UserRepository;
import com.example.ais.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestService {

    private final AuctionRequestRepository requestRepository;
    private final UserRepository userRepository;

    public RequestService(AuctionRequestRepository requestRepository,
                          UserRepository userRepository) {
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    public AuctionRequest create(String title, Double budget, String description, Long customerId) {

        User customer = userRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        AuctionRequest request = new AuctionRequest();
        request.setTitle(title);
        request.setBudget(budget);
        request.setDescription(description);
        request.setCustomer(customer);
        request.setStatus(RequestStatus.OPEN);

        return requestRepository.save(request);
    }

    public List<AuctionRequest> getAll() {
        return requestRepository.findAll();
    }

    public AuctionRequest getById(Long id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Request not found"));
    }
}