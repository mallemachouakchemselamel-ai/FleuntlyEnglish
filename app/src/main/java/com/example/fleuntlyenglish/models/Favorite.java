package com.example.fleuntlyenglish.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorites")
public class Favorite {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String learnerEmail;
    private String title;
    private String content;
    private String type;
    private long addedAt;

    public Favorite(String learnerEmail, String title,
                    String content, String type, long addedAt) {
        this.learnerEmail = learnerEmail;
        this.title = title;
        this.content = content;
        this.type = type;
        this.addedAt = addedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLearnerEmail() { return learnerEmail; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getType() { return type; }
    public long getAddedAt() { return addedAt; }
}
