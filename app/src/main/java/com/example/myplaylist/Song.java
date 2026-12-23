package com.example.myplaylist;

public class Song {
    private String title;
    private String artist;
    private String genre;
    private int seconds;

    public Song(String title, String artist, String genre, int seconds) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.seconds = seconds;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getGenre() {
        return genre;
    }

    public int getSeconds() {
        return seconds;
    }

    public String getDurationText() {
        int min = seconds / 60;
        int sec = seconds % 60;
        if (sec < 10) {
            return min + ":0" + sec;
        }
        return min + ":" + sec;
    }
}