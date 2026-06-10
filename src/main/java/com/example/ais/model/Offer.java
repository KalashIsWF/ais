package com.example.ais.model;

import jakarta.persistence.*;

@Entity
@Table(name = "offers")
public class Offer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double price;

    @Enumerated(EnumType.STRING)
    private OfferStatus status;

    @ManyToOne
    @JoinColumn(name = "request_id")
    private AuctionRequest request;

    @ManyToOne
    @JoinColumn(name = "contractor_id")
    private User contractor;

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public OfferStatus getStatus() { return status; }
    public void setStatus(OfferStatus status) { this.status = status; }

    public AuctionRequest getRequest() { return request; }
    public void setRequest(AuctionRequest request) { this.request = request; }

    public User getContractor() { return contractor; }
    public void setContractor(User contractor) { this.contractor = contractor; }
}