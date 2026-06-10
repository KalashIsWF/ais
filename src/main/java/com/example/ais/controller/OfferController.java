package com.example.ais.controller;

import com.example.ais.model.Offer;
import com.example.ais.service.OfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/offers")
public class OfferController {

    private final OfferService offerService;

    public OfferController(OfferService offerService) {
        this.offerService = offerService;
    }

    // Получить все предложения
    @GetMapping
    public List<Offer> getAllOffers() {
        return offerService.getAll();
    }

    // Создать предложение
    @PostMapping
    public Offer createOffer(@RequestBody Offer offer) {
        return offerService.create(
                offer.getPrice(),
                offer.getContractor().getId(),
                offer.getRequest().getId()
        );
    }

    // Заказчик принимает предложение
    @PutMapping("/{id}/accept")
    public void acceptOffer(@PathVariable Long id) {
        offerService.acceptOffer(id);
    }
}