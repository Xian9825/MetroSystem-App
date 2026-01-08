package org.example.metrosystecardapp.mvc_design.repository;

import org.example.metrosystecardapp.mvc_design.entity.Card;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;


/**
 * In production, we might just use JpaRepository or whatever specific database access for the actual database
 */

@Repository
public class MetroSystemRepository {


    //we can use ConcurrentHashmap here, after we ensure Card is thread safe
    private final ConcurrentMap<String, Card> cards = new ConcurrentHashMap<>();

    public void save(Card card) {
        cards.put(card.getCardId(), card);
    }

    public Optional<Card> findById(String cardId) {
        return Optional.ofNullable(cards.get(cardId));
    }
}

