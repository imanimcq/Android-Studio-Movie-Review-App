package com.example.finalproject;

import android.graphics.drawable.Drawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AddReview#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AddReview extends Fragment {

    private static final String ARG_IMAGE_ID = "image_id";
    private int imageResId;
    public int viewId;
    public Movie info;
    public MovieDatabase db;
    public MovieDAO moviedao;
    public ReviewDatabase reviewDB;
    public ReviewDAO reviewdao;
    public TextView title;
    public TextView year;
    public TextView rating;
    public TextView overview;
    public ExecutorService executorService = Executors.newSingleThreadExecutor();
    public RatingBar reviewRating;
    public TextView review;
    public ImageView clickedImage;

    public Handler handler = new Handler(Looper.getMainLooper());

    public AddReview() {
        // Required empty public constructor
    }


    public static AddReview newInstance(int imageResId) {
        AddReview fragment = new AddReview();
        Bundle args = new Bundle();
        args.putInt(ARG_IMAGE_ID, imageResId);
        fragment.setArguments(args);
        return fragment;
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
        View view = inflater.inflate(R.layout.fragment_add_review, container, false);
        ImageView imageView = view.findViewById(R.id.reviewImage);

        if (getArguments() != null) {
            viewId = getArguments().getInt("image_id");
            imageView.setImageResource(viewId);
        }
        title = view.findViewById(R.id.titleText);
        year = view.findViewById(R.id.yearText);
        overview = view.findViewById(R.id.overviewText);
        rating = view.findViewById(R.id.ratingText);


        return view;

    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        NavController navController = NavHostFragment.findNavController(this);
        db = MovieDatabase.getInstance(requireContext());
        reviewDB = ReviewDatabase.getInstance(requireContext());
        moviedao = db.movieDAO();
        reviewdao = reviewDB.reviewDAO();
        t.start();
        view.findViewById(R.id.Reviewbutton).setOnClickListener(v -> {
            review = view.findViewById(R.id.reviewText);
            reviewRating = view.findViewById(R.id.ratingBar);
            addReview();
            navController.navigate(R.id.action_review_to_dashboard);

        });
        view.findViewById(R.id.backButton).setOnClickListener(v -> {
            navController.navigate(R.id.action_review_to_dashboard);
        });
    }
    Thread t = new Thread(() -> {
        if(moviedao != null){
            info = moviedao.getMovieByPoster(viewId);
            if(info != null){
                String yearText = String.valueOf(info.releaseYear);
                handler.post(() -> {
                    title.setText(info.title);
                    year.setText(yearText);
                    overview.setText(info.overview);
                    rating.setText(info.IMDBrating);
                });
            }else{
                Log.i("add review","movie object is null");
            }
        }
    });
public void addReview(){
    executorService.execute(() -> {
        if(reviewdao != null){
            String text = review.getText().toString();
            String revTitle = title.getText().toString();
            float rating = reviewRating.getRating();
            Review add = new Review(viewId,text,rating,revTitle);
            reviewdao.insertReview(add);
            Log.i("add review", "review is ADDED");
            Log.i("add review", "num reviews: "+reviewdao.getReviews().size());

            }else {
            Log.i("add review", "review is null");
        }
    });
}


}