package com.example.finalproject;

import static androidx.core.content.ContentProviderCompat.requireContext;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import androidx.room.Room;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.net.ssl.HttpsURLConnection;


public class MainActivity extends AppCompatActivity {
public ExecutorService executorService = Executors.newSingleThreadExecutor();

public MovieDatabase movieDB;
public ReviewDatabase reviewDB;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

       new Thread(() -> {
            ReviewDatabase reviewDB = ReviewDatabase.getInstance(getApplicationContext());
            ReviewDAO reviewdao = reviewDB.reviewDAO();

            Review r1 = new Review(R.drawable.forrest_gump,"run forrest run",3.5f,"Forrest Gump");
            Review r2 = new Review(R.drawable.pulp_fiction,"i thought this was kill bill",2.5f,"Pulp Fiction");
            reviewdao.insertReview(r1);
            reviewdao.insertReview(r2);
        }).start();

        NavHostFragment navHostFragment =
                (NavHostFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.fragmentContainerView);

        assert navHostFragment != null;
        NavController navController = navHostFragment.getNavController();

        BottomNavigationView nav = findViewById(R.id.bottom_nav_bar);

        NavigationUI.setupWithNavController(nav, navController);


        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            int id = destination.getId();
            if(id == R.id.addReview){
                nav.setVisibility(View.GONE);
            }
            else{
                nav.setVisibility(View.VISIBLE);
            }
        });



    }





}

