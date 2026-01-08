package org.example.metrosystecardapp.mvc_design.controller;

import org.example.metrosystecardapp.mvc_design.dto.AddBalanceRequest;
import org.example.metrosystecardapp.mvc_design.dto.DispenseTicketRequest;
import org.example.metrosystecardapp.mvc_design.entity.Card;
import org.example.metrosystecardapp.mvc_design.entity.Ticket;
import org.example.metrosystecardapp.mvc_design.service.MetroSystemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ticketing")
public class MetroSystemController {

    private final MetroSystemService metroService;

    public MetroSystemController(MetroSystemService metroService) {
        this.metroService = metroService;
    }

    /**
     * 1.Issue Card
     */
    @PostMapping("/cards")
    public ResponseEntity<Card> issueCard() {
        return ResponseEntity.ok(metroService.issueCard());
    }


    /**
     * 2.Add Money
     */
    @PatchMapping("/add-balance")
    public ResponseEntity<Double> addBalance(@RequestBody AddBalanceRequest request) {
        double newBalance = metroService.addMoney(request.getCardId(), request.getAmount());
        return ResponseEntity.ok(newBalance);
    }


    /**
     * 3.Dispense Ticket
     */
    @PostMapping("/dispense")
    public ResponseEntity<Ticket> dispenseTicket(@RequestBody DispenseTicketRequest request) {
        Ticket ticket = metroService.dispenseTicket(request.getCardId(),
                request.getSource(),
                request.getDestination(),
                request.getFare());
        return ResponseEntity.ok(ticket);
    }
}

