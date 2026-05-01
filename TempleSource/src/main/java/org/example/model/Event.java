package org.example.model;

public class Event {
    public int id;
    public String title;
    public String dateLabel;
    public int day;
    public String month;
    public String year;
    public String location;
    public String description;
    public String category;
    public boolean freeEntry;
    public String emoji;
    public String timeRange;
    public boolean requiresRegistration;

    public Event(int id, String title, String dateLabel, int day, String month, String year,
                 String location, String description, String category, boolean freeEntry,
                 String emoji, String timeRange, boolean requiresRegistration) {
        this.id = id; this.title = title; this.dateLabel = dateLabel;
        this.day = day; this.month = month; this.year = year;
        this.location = location; this.description = description;
        this.category = category; this.freeEntry = freeEntry;
        this.emoji = emoji; this.timeRange = timeRange;
        this.requiresRegistration = requiresRegistration;
    }
}
