package com.example.fleuntlyenglish.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "quiz_results")
public class QuizResult {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String learnerEmail;
    private String level;
    private int score;
    private int totalQuestions;
    private long completedAt;

    public QuizResult(String learnerEmail, String level,
                      int score, int totalQuestions,
                      long completedAt) {
        this.learnerEmail = learnerEmail;
        this.level = level;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.completedAt = completedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLearnerEmail() {
        return learnerEmail;
    }

    public String getLevel() {
        return level;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public long getCompletedAt() {
        return completedAt;
    }
}