package com.ticketbooking.model;

import java.util.LinkedList;
import java.util.Queue;

public class WaitingListManager {
    private final Queue<String> waitingList = new LinkedList<>();

    public synchronized void addToWaitingList(String customer) {
        waitingList.offer(customer);
    }

    public synchronized String getNextCustomer() {
        return waitingList.poll();
    }
}
