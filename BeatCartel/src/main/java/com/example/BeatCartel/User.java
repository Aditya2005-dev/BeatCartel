package com.example.BeatCartel;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User {

    @Id
    private int uid;

    private String aname;
    private String bname;
    private String genre;

    // Stores the location of the uploaded file
    private String audioPath;

    // Getter and Setter for uid
    public void setUid(int uid) {
        this.uid = uid;
    }

    public int getUid() {
        return uid;
    }

    // Getter and Setter for aname
    public void setAname(String aname) {
        this.aname = aname;
    }

    public String getAname() {
        return aname;
    }

    // Getter and Setter for bname
    public void setBname(String bname) {
        this.bname = bname;
    }

    public String getBname() {
        return bname;
    }

    // Getter and Setter for genre
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    // Getter and Setter for audioPath
    public void setAudioPath(String audioPath) {
        this.audioPath = audioPath;
    }

    public String getAudioPath() {
        return audioPath;
    }
}