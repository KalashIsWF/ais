package com.example.ais.repository;

import com.example.ais.model.AuctionRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuctionRequestRepository extends JpaRepository<AuctionRequest, Long> {
}