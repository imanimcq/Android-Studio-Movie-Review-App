package com.example.finalproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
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

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link EditReview#newInstance} factory method to
 * create an instance of this fragment.
 */
public class EditReview extends Fragment {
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
        public TextView reviewtext;
        private Review review;
        public ImageView clickedImage;

        public Handler handler = new Handler(Looper.getMainLooper());
        public EditReview() {
            // Required empty public constructor
        }


        public static com.example.finalproject.EditReview newInstance(Review review) {
            com.example.finalproject.EditReview fragment = new com.example.finalproject.EditReview();
            Bundle args = new Bundle();
            args.putSerializable("review", review);
            fragment.setArguments(args);
            return fragment;
        }

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {
            // Inflate the layout for this fragment
            NavController navController = NavHostFragment.findNavController(this);
            View view = inflater.inflate(R.layout.fragment_edit_review, container, false);
            ImageView imageView = view.findViewById(R.id.reviewImage);
            title = view.findViewById(R.id.titleText);
            year = view.findViewById(R.id.yearText);
            overview = view.findViewById(R.id.overviewText);
            rating = view.findViewById(R.id.ratingText);
            reviewtext = view.findViewById(R.id.reviewText);
            reviewRating = view.findViewById(R.id.ratingBar);

            if (getArguments() != null) {
                review = (Review) getArguments().getSerializable("review");
                if(review != null){
                    reviewtext.setText(review.reviewText);
                    reviewRating.setRating(review.rating);
                    imageView.setImageResource(review.movieID);
                }

            }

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
            view.findViewById(R.id.Finishbutton).setOnClickListener(v -> {

                updateReview();
                navController.navigate(R.id.action_editReview_to_dashboard);

            });
            view.findViewById(R.id.backButton).setOnClickListener(v -> {
                navController.navigate(R.id.action_editReview_to_profile);
            });
        }
        Thread t = new Thread(() -> {
            if(moviedao != null){
                info = moviedao.getMovieByPoster(review.movieID);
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
        public void updateReview(){
            executorService.execute(() -> {
                if(reviewdao != null){
                    review.rating = reviewRating.getRating();
                    review.reviewText =  reviewtext.getText().toString();
                    reviewdao.updateReview(review);

                }else {
                    Log.i("update review", "reviewDAO is null");
                }
            });
        }



}