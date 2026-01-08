package org.example.metrosystecardapp.mvc_design.service;

import org.example.metrosystecardapp.mvc_design.entity.Card;
import org.example.metrosystecardapp.mvc_design.entity.Ticket;
import org.example.metrosystecardapp.mvc_design.repository.MetroSystemRepository;
import org.springframework.stereotype.Service;

@Service
public class MetroSystemService {

    private final MetroSystemRepository metroRepository;

    public MetroSystemService(MetroSystemRepository metroRepository) {
        this.metroRepository = metroRepository;
    }

    public Card issueCard() {
        Card card = new Card();
        metroRepository.save(card);
        return card;
    }

    public double addMoney(String cardId, double amount) {
        //in production, I'll probably have a custom exception for this, and also use controller advice to catch the exception and return a response
        Card card = metroRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        card.addBalance(amount);
        return card.getBalance();
    }


    public Ticket dispenseTicket(String cardId, String source, String destination, double fare) {
        Card card = metroRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        card.deductFare(fare);

        return new Ticket(source, destination, fare);
    }
}

