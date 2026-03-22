package com.example.moviedb;

/**
 * Movie model class
 * Represents a single movie object
 */
public class Movie {

    // Movie attributes
    private String title;
    private int year;
    private String genre;
    private String poster;

    /**
     * Constructor with validation
     */
    public Movie(String title, int year, String genre, String poster) {
        // If title is null → assign default value
        this.title = (title != null) ? title : "Unknown Title";

        // If year is invalid (negative) → set to 0
        this.year = (year > 0) ? year : 0;

        // If genre is null → assign default
        this.genre = (genre != null) ? genre : "Unknown Genre";

        // If poster is null → assign default
        this.poster = (poster != null) ? poster : "default_poster";
    }

    // Getter methods
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPoster() { return poster; }
}