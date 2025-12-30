package com.cloudgaming.tvapp;

public class GameItem {
    private String title;
    private String url;
    private int imageRes;

    public GameItem(String title, String url, int imageRes) {
        this.title = title;
        this.url = url;
        this.imageRes = imageRes;
    }

    public String getTitle() { return title; }
    public String getUrl() { return url; }
    public int getImageRes() { return imageRes; }
}
