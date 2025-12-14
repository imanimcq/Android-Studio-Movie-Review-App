package com.example.finalproject;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Review.class,Movie.class}, version = 7)
public abstract class ReviewDatabase extends RoomDatabase
{
    private static ReviewDatabase instance;
    public abstract ReviewDAO reviewDAO();
    public static synchronized ReviewDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    ReviewDatabase.class,
                    "review_db"
            ).fallbackToDestructiveMigration().build();
        }
        return instance;
    }
}
