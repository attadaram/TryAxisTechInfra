package org.example.model;

public class CalendarEvent {
    public int day;
    public String title;
    public String type;
    public String colorClass;

    public CalendarEvent(int day, String title, String type, String colorClass) {
        this.day = day; this.title = title;
        this.type = type; this.colorClass = colorClass;
    }
}
