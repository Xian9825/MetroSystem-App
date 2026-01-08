package org.example.metrosystecardapp.oop_design;

public class MetroApp {
    public static void main(String[] args) {
        MetroSystem metroSystem = new MetroSystem();

        // 1. Issue card
        Card card = metroSystem.createNewCard();
        System.out.println("Card issued: " + card.getCardId());

        // 2. Add balance
        metroSystem.addMoney(card.getCardId(), 100.0);
        System.out.println("Balance: " + card.getBalance());

        // 3. Issue ticket
        Ticket ticket = metroSystem.createTicketFromCard(
                card.getCardId(), "Station A", "Station B"
        );

        System.out.println(ticket);
        System.out.println("Remaining balance: " + card.getBalance());
    }
}
