package org.example.metrosystecardapp.oop_design;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void newCardHasZeroBalance() {
        Card card = new Card();
        assertEquals(0.0, card.getBalance());
    }

    @Test
    void addBalanceIncreasesBalance() {
        Card card = new Card();
        card.addBalance(50.0);
        assertEquals(50.0, card.getBalance());
    }

    @Test
    void deductFareReducesBalance() {
        Card card = new Card();
        card.addBalance(100.0);
        card.deductFare(30.0);
        assertEquals(70.0, card.getBalance());
    }

    @Test
    void deductFareWithInsufficientBalanceThrowsException() {
        Card card = new Card();
        card.addBalance(10.0);

        assertThrows(
                IllegalStateException.class,
                () -> card.deductFare(30.0)
        );
    }
}
