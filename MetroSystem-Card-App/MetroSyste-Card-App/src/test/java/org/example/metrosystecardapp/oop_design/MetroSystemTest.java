package org.example.metrosystecardapp.oop_design;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MetroSystemTest {

    @Test
    void createNewCardCreatesNewCard() {
        MetroSystem metroSystem = new MetroSystem();
        Card card = metroSystem.createNewCard();

        assertNotNull(card);
        assertNotNull(card.getCardId());
    }

    @Test
    void addMoneyUpdatesCardBalance() {
        MetroSystem metroSystem = new MetroSystem();
        Card card = metroSystem.createNewCard();

        metroSystem.addMoney(card.getCardId(), 100.0);

        assertEquals(100.0, card.getBalance());
    }

    @Test
    void addMoneyToInvalidCardThrowsException() {
        MetroSystem metroSystem = new MetroSystem();

        assertThrows(
                IllegalArgumentException.class,
                () -> metroSystem.addMoney("invalid-id", 50.0)
        );
    }
    @Test
    void createTicketFromCardDeductsFareFromCard() {
        Card card = new Card();
        card.addBalance(100.0);

        MetroSystem MetroSystem = new MetroSystem();
        Ticket ticket = MetroSystem.createTicketFromCard(
                card.getCardId(), "Station A", "Station B"
        );

        assertNotNull(ticket);
        assertEquals(70.0, card.getBalance()); // 100 - 30
    }

    @Test
    void createTicketFromCardWithInsufficientBalanceThrowsException() {
        Card card = new Card();
        card.addBalance(10.0);

        MetroSystem MetroSystem = new MetroSystem();

        assertThrows(
                IllegalStateException.class,
                () -> MetroSystem.createTicketFromCard(card.getCardId(), "A", "B")
        );
    }
}
