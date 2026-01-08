package org.example.metrosystecardapp.oop_design;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MetroSystem {

    // for production, we might use ConcurrentHashmap, after we ensure Card is thread safe
    private final ConcurrentHashMap<String, Card> cards;

    public MetroSystem() {
        this.cards = new ConcurrentHashMap<>();
    }

    // 1) create a new card from the metroSystem
    public Card createNewCard() {
        Card card = new Card();
        cards.put(card.getCardId(), card);
        return card;
    }

    // 2) add money to the metroSystem (top up a card)
    public double addMoney(String cardId, double amount) {
        Card card = getCardOrThrow(cardId);
        card.addBalance(amount);
        return card.getBalance();
    }

    // 3) create a ticket from card (deduct fare + issue ticket)
    public Ticket createTicketFromCard(String cardId, String source, String destination) {
        Card card = getCardOrThrow(cardId);

        double fare = calculateFare(source, destination);
        card.deductFare(fare);

        return new Ticket(source, destination, fare);
    }

    private Card getCardOrThrow(String cardId) {
        if (cardId == null || cardId.isBlank()) {
            throw new IllegalArgumentException("cardId required");
        }
        Card card = cards.get(cardId);
        if (card == null) {
            throw new IllegalArgumentException("Card not found: " + cardId);
        }
        return card;
    }

    // Simulate fare calculation
    private double calculateFare(String source, String destination) {
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("source required");
        }
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("destination required");
        }
        if (source.equalsIgnoreCase(destination)) {
            return 0.0;
        }
        return 2.75;
    }
}
