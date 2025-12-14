package com.example.finalproject;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(entities = {Review.class,Movie.class}, version = 7)
public abstract class MovieDatabase extends RoomDatabase
{
    private static MovieDatabase instance;
    public abstract MovieDAO movieDAO();
    public static synchronized MovieDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    MovieDatabase.class,
                    "movie_db"
            ).fallbackToDestructiveMigration().build();
        }
        return instance;
    }
}

