package com.ticketbooking.main;

import com.ticketbooking.service.BookingManager;

public class Main {
    public static void main(String[] args) {
        BookingManager manager = new BookingManager();
        manager.simulateBookings();  // Run sample booking simulation
    }
}
