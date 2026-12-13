package com.example.fleuntlyenglish.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.OnConflictStrategy;

import com.example.fleuntlyenglish.models.Learner;

@Dao
public interface LearnerDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insertLearner(Learner learner);

    @Query("SELECT * FROM learners WHERE email = :email LIMIT 1")
    Learner getLearnerByEmail(String email);

    @Query("SELECT COUNT(*) FROM learners")
    int getLearnerCount();
}