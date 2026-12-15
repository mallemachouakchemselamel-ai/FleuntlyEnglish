package com.example.fleuntlyenglish.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.fleuntlyenglish.models.QuizResult;

import java.util.List;

@Dao
public interface QuizResultDao {

    @Insert
    void insertResult(QuizResult result);

    @Query("SELECT * FROM quiz_results WHERE learnerEmail = :email ORDER BY completedAt DESC")
    List<QuizResult> getResultsByEmail(String email);

    @Query("SELECT * FROM quiz_results WHERE learnerEmail = :email AND level = :level ORDER BY completedAt DESC")
    List<QuizResult> getResultsByLevel(String email, String level);
}
