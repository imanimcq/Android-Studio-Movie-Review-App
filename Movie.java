package com.example.finalproject;



import android.content.Context;
import android.provider.ContactsContract;

import androidx.room.Dao;
import androidx.room.Database;
import androidx.room.Delete;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.Insert;
import androidx.room.PrimaryKey;
import androidx.room.Query;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.Update;

import java.util.List;



@Entity(indices = {@Index(value = "title", unique = true)})
public class Movie {
    @PrimaryKey(autoGenerate = true)
    int id;

    public String title;
    public int releaseYear;
    public String overview;
    public int posterID;
    public String IMDBrating;



    public Movie(String title, int releaseYear,int posterID,String overview, String IMDBrating)
    {
        this.title = title;
        this.releaseYear = releaseYear;
        this.posterID =posterID;
        this.overview =overview;
        this.IMDBrating = IMDBrating;
    }

    public int getPoster(){
        return this.posterID;
    }





}
