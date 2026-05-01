package org.example.model;

public class DarshanSlot {
    public String id;
    public String time;
    public int capacity;
    public int booked;
    public String session;

    public int getAvailable() { return capacity - booked; }
    public boolean isFull()   { return booked >= capacity; }
    public int getPercentBooked() { return (booked * 100) / capacity; }

    public DarshanSlot(String id, String time, int capacity, int booked, String session) {
        this.id = id; this.time = time; this.capacity = capacity;
        this.booked = booked; this.session = session;
    }
}
