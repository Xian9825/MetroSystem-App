package org.example.metrosystecardapp.mvc_design.entity;

import java.util.Objects;
import java.util.UUID;

/**
 * For simplicity, not thread safe
 * for production, I would probably add synchronized to the addBalance and deductFare methods
 * or use AtomicLong for balance
 */
public class Card {
    // better to use string here because immutable
    private final String cardId;
    private double balance;

    public Card() {
        this.cardId = UUID.randomUUID().toString();
        this.balance = 0.0;
    }

    public String getCardId() {
        return this.cardId;
    }

    public double getBalance() {
        return this.balance;
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if( o == null || getClass() != o.getClass()){
            return false;
        }
        Card card = (Card) o;
        return Objects.equals( this.cardId, card.cardId);
    }

    public void addBalance(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.balance += amount;
    }

    public void deductFare(double fare) {
        if (fare > balance) {
            throw new IllegalStateException("Insufficient balance");
        }
        balance -= fare;
    }
}
