package com.asdevelopers.freeflix.models;

import java.util.ArrayList;
import java.util.LinkedList;

public class TVShow {
    private String name;
    private String id;
    private String thumbnailLink;
    private String year;
    private String plot;
    private String cast;
    private int seasons;
    private int[] episodes;

    private LinkedList<TVShowFile> availableEpisodes;



    public TVShow(String name, String id, String thumbnailLink, String year, String plot, int seasons, String cast) {
        this.name = name;
        this.id = id;
        this.thumbnailLink = thumbnailLink;
        this.year = year;
        this.plot = plot;
        this.seasons = seasons;
        this.episodes = new int[this.seasons];

        this.availableEpisodes = new LinkedList<>();
        this.cast = cast;
    }

    public TVShow() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getThumbnailLink() {
        return thumbnailLink;
    }

    public void setThumbnailLink(String thumbnailLink) {
        this.thumbnailLink = thumbnailLink;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getPlot() {
        return plot;
    }

    public void setPlot(String plot) {
        this.plot = plot;
    }

    public String getCast() {
        return cast;
    }

    public void setCast(String cast) {
        this.cast = cast;
    }

    public int getSeasons() {
        return seasons;
    }

    public void setSeasons(int seasons) {
        this.seasons = seasons;
        this.episodes = new int[this.seasons];
    }

    public LinkedList<TVShowFile> getAvailableEpisodes() {
        return availableEpisodes;
    }

    public void setAvailableEpisodes(LinkedList<TVShowFile> availableEpisodes) {
        this.availableEpisodes = availableEpisodes;
    }

    public void addEpisode(TVShowFile tvShowFile) {
        this.availableEpisodes.add(tvShowFile);
    }
}
