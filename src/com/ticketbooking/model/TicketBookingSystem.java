package com.ticketbooking.model;

import java.util.*;

public class TicketBookingSystem {
    private int availableSeats;
    private final Set<String> bookedCustomers = new HashSet<>();
    private final WaitingListManager waitingListManager = new WaitingListManager();

    public TicketBookingSystem(int totalSeats) {
        this.availableSeats = totalSeats;
    }

    public synchronized boolean bookSeat(String customer) {
        if (availableSeats > 0) {
            bookedCustomers.add(customer);
            availableSeats--;
            System.out.println(customer + " successfully booked a seat.");
            return true;
        } else {
            System.out.println(customer + " added to waiting list.");
            waitingListManager.addToWaitingList(customer);
            return false;
        }
    }

    public synchronized void cancelSeat(String customer) {
        if (bookedCustomers.remove(customer)) {
            availableSeats++;
            System.out.println(customer + "'s booking has been cancelled.");
            String nextInLine = waitingListManager.getNextCustomer();
            if (nextInLine != null) {
                bookSeat(nextInLine);
            }
        } else {
            System.out.println(customer + " has no booking to cancel.");
        }
    }
}
