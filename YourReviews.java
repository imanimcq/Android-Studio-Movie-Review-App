package com.example.finalproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;

public class YourReviews extends Fragment {
    public ReviewDatabase reviewDB;
    public ReviewDAO reviewdao;
    public Handler handler = new Handler(Looper.getMainLooper());

    public YourReviews() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        NavController navController = NavHostFragment.findNavController(this);
       View view = inflater.inflate(R.layout.fragment_edit_profile, container, false);
        reviewDB = ReviewDatabase.getInstance(requireContext());
        reviewdao = reviewDB.reviewDAO();
       recycler = view.findViewById(R.id.reviewRecycler);
       recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
       new Thread(() -> {
           List <Review> reviewList = reviewdao.getReviews();
           ArrayList<Review> reviewArrayList = new ArrayList<>(reviewList);
           adapter = new ReviewAdapter(reviewArrayList,requireContext());
           recycler.setAdapter(adapter);

       }).start();




        return view;
    }
    RecyclerView recycler;
    public ReviewAdapter adapter;



    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);



    }




}