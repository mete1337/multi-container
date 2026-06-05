package com.example.entites;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class toDoUpdate {

    private String title;

    private String description;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private Date date;

    private boolean completed;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
