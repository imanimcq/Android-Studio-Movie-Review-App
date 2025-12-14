package com.example.finalproject;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;
@Entity
public class Review implements Serializable {
    @PrimaryKey(autoGenerate = true)
    int id;

   public int movieID;
   public String reviewText;
   public String movieTitle;
   public float rating;

    public Review(int movieID,String reviewText,float rating, String movieTitle){
        this.movieID = movieID;
        this.reviewText = reviewText;
        this.rating = rating;
        this.movieTitle = movieTitle;
    }
}
