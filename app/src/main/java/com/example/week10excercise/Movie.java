package com.example.week10excercise;
public class Movie {
    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    public Movie(String title, Integer year, String genre, String posterResource) {
        // Null/Error checking as per requirement #1
        this.title = (title != null) ? title : "Unknown Title";
        this.year = (year != null) ? year : 0;
        this.genre = (genre != null) ? genre : "N/A";
        this.posterResource = (posterResource != null) ? posterResource : "placeholder_image";
    }

    // Getters
    public String getTitle() { return title; }
    public Integer getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPosterResource() { return posterResource; }
}