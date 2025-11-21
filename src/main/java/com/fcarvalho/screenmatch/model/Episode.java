package com.fcarvalho.screenmatch.model;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Episode {
    private String title;
    private Integer season;
    private Integer episode;
    private Double rating;
    private LocalDate released;

    public Episode(Integer season, EpisodeDTO edto) {
        this.season = season;
        this.title = edto.title();
        this.episode = edto.episode();

        try {
            this.rating = Double.valueOf(edto.rating());
        } catch (NumberFormatException e) {
            this.rating = 0.0;
        }

        try {
            this.released = LocalDate.parse(edto.released());
        } catch (DateTimeParseException e) {
            this.released = null;
        }
    }

    public Integer getSeason() {
        return season;
    }

    public void setSeason(Integer season) {
        this.season = season;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getEpisode() {
        return episode;
    }

    public void setEpisode(Integer episode) {
        this.episode = episode;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public LocalDate getReleased() {
        return released;
    }

    public void setReleased(LocalDate released) {
        this.released = released;
    }

    @Override
    public String toString() {
        return "Episode{" +
                "title='" + title + '\'' +
                ", season=" + season +
                ", episode=" + episode +
                ", rating=" + rating +
                ", released=" + released +
                '}';
    }
}
