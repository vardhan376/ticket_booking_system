package com.ticketbooking.model;

public class TicketBookingTask implements Runnable {
    private final String customerName;
    private final TicketBookingSystem system;

    public TicketBookingTask(String customerName, TicketBookingSystem system) {
        this.customerName = customerName;
        this.system = system;
    }

    @Override
    public void run() {
        system.bookSeat(customerName);

        // Simulate random cancellation (optional)
        try {
            Thread.sleep(1000);
            if (Math.random() < 0.2) { // 20% chance to cancel
                system.cancelSeat(customerName);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
