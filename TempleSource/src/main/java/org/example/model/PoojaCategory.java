package org.example.model;

import java.util.List;

public class PoojaCategory {
    public String id;
    public String type;
    public String name;
    public String description;
    public int price;
    public String duration;
    public int priestsNeeded;
    public String emoji;
    public List<String> includes;

    public PoojaCategory(String id, String type, String name, String description,
                         int price, String duration, int priestsNeeded, String emoji,
                         List<String> includes) {
        this.id = id; this.type = type; this.name = name;
        this.description = description; this.price = price;
        this.duration = duration; this.priestsNeeded = priestsNeeded;
        this.emoji = emoji; this.includes = includes;
    }
}
