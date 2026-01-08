package org.example.metrosystecardapp.mvc_design.dto;

public class DispenseTicketRequest {
    private String cardId;
    private String source;
    private String destination;
    private double fare;

    public String getCardId() { return cardId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getFare() { return fare; }
}

