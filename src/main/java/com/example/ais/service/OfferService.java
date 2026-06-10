package com.example.ais.service;

import com.example.ais.model.*;
import com.example.ais.repository.*;
import com.example.ais.model.OfferStatus;
import com.example.ais.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfferService {

    private final OfferRepository offerRepository;
    private final AuctionRequestRepository requestRepository;
    private final UserRepository userRepository;

    public OfferService(OfferRepository offerRepository,
                        AuctionRequestRepository requestRepository,
                        UserRepository userRepository) {
        this.offerRepository = offerRepository;
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    public Offer create(Double price, Long contractorId, Long requestId) {

        User contractor = userRepository.findById(contractorId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        AuctionRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new NotFoundException("Request not found"));

        Offer offer = new Offer();
        offer.setPrice(price);
        offer.setContractor(contractor);
        offer.setRequest(request);
        offer.setStatus(OfferStatus.PENDING);

        return offerRepository.save(offer);
    }

    public List<Offer> getAll() {
        return offerRepository.findAll();
    }
    public void acceptOffer(Long id) {

        Offer offer = offerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Offer not found"));

        // 1. Принять выбранный оффер
        offer.setStatus(OfferStatus.ACCEPTED);

        // 2. Получить все офферы этой заявки
        List<Offer> offers = offerRepository.findByRequestId(
                offer.getRequest().getId()
        );

        // 3. Отклонить остальные
        for (Offer o : offers) {
            if (!o.getId().equals(id)) {
                o.setStatus(OfferStatus.REJECTED);
            }
        }

        // 4. Обновить статус заявки
        AuctionRequest request = offer.getRequest();
        request.setStatus(RequestStatus.IN_PROGRESS);

        // 5. Сохранить всё
        offerRepository.saveAll(offers);
        requestRepository.save(request);
    }
}