package org.example.model;

import java.util.List;

public class GalleryAlbum {
    public String id;
    public String title;
    public String coverEmoji;
    public int photoCount;
    public String year;
    public List<String> photoEmojis;

    public GalleryAlbum(String id, String title, String coverEmoji,
                        int photoCount, String year, List<String> photoEmojis) {
        this.id = id; this.title = title; this.coverEmoji = coverEmoji;
        this.photoCount = photoCount; this.year = year; this.photoEmojis = photoEmojis;
    }
}
