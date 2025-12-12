package com.asdevelopers.freeflix.models;

import java.io.File;

public class TVShowFile {
    private File file;
    private String id;
    int season;
    int episode;

    public TVShowFile(File file, String id, int season, int episode) {
        this.file = file;
        this.id = id;
        this.season = season;
        this.episode = episode;
    }
}
