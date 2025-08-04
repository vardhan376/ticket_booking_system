package com.ticketbooking.service;

import com.ticketbooking.model.TicketBookingSystem;
import com.ticketbooking.model.TicketBookingTask;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BookingManager {
    private final TicketBookingSystem system = new TicketBookingSystem(5); // total 5 seats
    private final ExecutorService executor = Executors.newFixedThreadPool(3);

    public void simulateBookings() {
        // Simulate 8 customers trying to book
        for (int i = 1; i <= 8; i++) {
            executor.submit(new TicketBookingTask("Customer-" + i, system));
        }
        executor.shutdown();
    }
}
