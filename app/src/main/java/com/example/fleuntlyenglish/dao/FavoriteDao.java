package com.example.fleuntlyenglish.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.fleuntlyenglish.models.Favorite;

import java.util.List;

@Dao
public interface FavoriteDao {

    @Insert
    void insertFavorite(Favorite favorite);

    @Delete
    void deleteFavorite(Favorite favorite);

    @Query("SELECT * FROM favorites WHERE learnerEmail = :email ORDER BY addedAt DESC")
    List<Favorite> getFavoritesByEmail(String email);

    @Query("SELECT * FROM favorites WHERE learnerEmail = :email AND title = :title")
    Favorite getFavoriteByTitle(String email, String title);
}