package com.example.finalproject;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ReviewDAO
{
    @Insert
    void insertReview(Review r);
    @Update
    void updateReview(Review r);
    @Delete
    void deleteReview(Review r);
    @Query("Select * from Review where id = :id")
    Review getReview(int id);
    @Query("SELECT * FROM Review WHERE movieID = :movieID LIMIT 1")
    Review getReviewByMovie(int movieID);
    @Query("Select * FROM Review")
    List<Review> getReviews();

}