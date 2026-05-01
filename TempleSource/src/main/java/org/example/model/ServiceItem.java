package org.example.model;

public class ServiceItem {
    public String id;
    public String deity;
    public String name;
    public String description;
    public int price;
    public String duration;
    public String emoji;
    public String frequency;

    public ServiceItem(String id, String deity, String name, String description,
                       int price, String duration, String emoji, String frequency) {
        this.id = id; this.deity = deity; this.name = name;
        this.description = description; this.price = price;
        this.duration = duration; this.emoji = emoji; this.frequency = frequency;
    }
}
