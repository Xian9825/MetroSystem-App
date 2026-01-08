package org.example.metrosystecardapp.mvc_design;

import org.example.metrosystecardapp.mvc_design.entity.Card;
import org.example.metrosystecardapp.mvc_design.entity.Ticket;
import org.example.metrosystecardapp.mvc_design.repository.MetroSystemRepository;
import org.example.metrosystecardapp.mvc_design.service.MetroSystemService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MetroSystemServiceTest {

    private MetroSystemRepository repo;
    private MetroSystemService service;

    @BeforeEach
    void setup() {
        repo = Mockito.mock(MetroSystemRepository.class);
        service = new MetroSystemService(repo);
    }

    /**
     * 1.Issue Card
     */
    @Test
    void issueCard_shouldSaveCardAndReturnIt() {

        // Because issueCard creates a new Card, we want repo.save() to accept anything
        doAnswer(invocation -> null).when(repo).save(any(Card.class));

        Card card = service.issueCard();

        assertNotNull(card);
        assertNotNull(card.getCardId());
        assertEquals(0.0, card.getBalance());

        verify(repo, times(1)).save(any(Card.class));
    }

    /**
     * 2.Add Money
     */
    @Test
    void addMoney_shouldIncreaseBalance() {
        Card card = new Card();
        card.addBalance(10);

        when(repo.findById(card.getCardId())).thenReturn(Optional.of(card));

        double updated = service.addMoney(card.getCardId(), 5);

        assertEquals(15.0, updated);
        assertEquals(15.0, card.getBalance());

        verify(repo).findById(card.getCardId());
    }


    @Test
    void addMoney_cardNotFound_shouldThrow() {
        when(repo.findById("ABC")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.addMoney("ABC", 10));
    }



    /**
     * 3.Dispense Ticket
     */
    @Test
    void dispenseTicket_shouldDeductBalanceAndReturnTicket() {
        Card card = new Card();
        card.addBalance(20);

        when(repo.findById(card.getCardId())).thenReturn(Optional.of(card));

        Ticket ticket = service.dispenseTicket(
                card.getCardId(),
                "StationA",
                "StationB",
                5.0
        );

        assertNotNull(ticket);
        assertEquals(15.0, card.getBalance());
        assertEquals(5.0, ticket.getFare());
        assertTrue(ticket.toString().contains("StationA"));

        verify(repo).findById(card.getCardId());
    }
}



