package com.example.finalproject;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MovieDAO
{
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertMovie(Movie m);
    @Update
    void updateMovie(Movie m);
    @Delete
    void deleteMovie(Movie m);
    @Query("Select * from Movie where id = :id")
    Movie getMovie(int id);
    @Query("SELECT * FROM Movie WHERE posterID = :posterID LIMIT 1")
    Movie getMovieByPoster(int posterID);
    @Query("Select * from Movie")
    List<Movie> getMovies();

}