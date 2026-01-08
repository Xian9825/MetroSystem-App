package org.example.metrosystecardapp.mvc_design.entity;

import java.time.LocalDateTime;

public class Ticket {
    private final String source;
    private final String destination;
    private final double fare;
    private final LocalDateTime issueTime;

    public Ticket(String source, String destination, double fare) {
        this.source = source;
        this.destination = destination;
        this.fare = fare;
        this.issueTime = LocalDateTime.now();
    }

    public double getFare() {
        return fare;
    }

    @Override
    public String toString() {
        return "Ticket from " + source + " to " +
                destination + " | Fare: " + fare +
                " | Issued at: " + issueTime;
    }
}
