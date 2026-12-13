package com.example.fleuntlyenglish.models;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "learners",
        indices = {@Index(value = {"email"}, unique = true)}
)
public class Learner {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;
    private int age;
    private String level;
    private String email;
    private String passwordHash;
    private String passwordSalt;

    public Learner(String name, int age, String level,
                   String email, String passwordHash,
                   String passwordSalt) {
        this.name = name;
        this.age = age;
        this.level = level;
        this.email = email;
        this.passwordHash = passwordHash;
        this.passwordSalt = passwordSalt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getLevel() {
        return level;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getPasswordSalt() {
        return passwordSalt;
    }
}
