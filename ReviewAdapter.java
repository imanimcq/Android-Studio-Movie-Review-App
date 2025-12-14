package com.example.finalproject;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;
import java.util.List;

public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder> {
    private List<Review> reviewList;
   Context context;
   public ReviewDatabase reviewDB = ReviewDatabase.getInstance(context);
   public ReviewDAO reviewdao = reviewDB.reviewDAO();
    public ReviewAdapter(List<Review> reviewList, Context context) {
        this.reviewList = reviewList;
        this.context = context;
    }




    @NonNull
    @Override
    public ReviewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.review_item, parent, false);
        return new ReviewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReviewViewHolder holder, int position) {
        Review r = reviewList.get(position);
        holder.title.setText(r.movieTitle);
        holder.ratingBar.setRating(r.rating);
        holder.review.setText(String.valueOf(r.reviewText));
        holder.poster.setImageResource(r.movieID);  // if you're storing image IDs



        // Edit button click
        holder.editButton.setOnClickListener(v -> {
            showEditDialog(r,position);
        });

        // Delete button click
        holder.deleteButton.setOnClickListener(v -> {
            new Thread(()->{
                reviewdao.deleteReview(r);
            }).start();
            reviewList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, reviewList.size());
            Toast.makeText(context, "Review for "+r.movieTitle + " has been deleted", Toast.LENGTH_SHORT).show();
        });
    }

    private void showEditDialog(Review review, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Edit Review");

        // Create EditTexts programmatically
        LinearLayout layout = new LinearLayout(context);
        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );


        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        EditText editText = new EditText(context);
        editText.setHint("Write a Review...");
        editText.setText(review.reviewText);
        layout.addView(editText);

        RatingBar editRating = new RatingBar(context);
        editRating.setNumStars(5);
        editRating.setStepSize(1f);
        editRating.setLayoutParams(params);
        editRating.setRating(review.rating);
        layout.addView(editRating);

        builder.setView(layout);

        builder.setPositiveButton("Save", (dialog, which) -> {
            review.rating = editRating.getRating();
            review.reviewText = editText.getText().toString();
            // Update Room database in background
            new Thread(() -> reviewdao.updateReview(review)).start();
            // Update RecyclerView
            notifyItemChanged(position);
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        builder.show();
    }


    @Override
    public int getItemCount() {
        return reviewList.size();
    }

    static class ReviewViewHolder extends RecyclerView.ViewHolder {

        ImageView poster;
        TextView title, review;
        RatingBar ratingBar;
        Button editButton, deleteButton;

        public ReviewViewHolder(@NonNull View itemView) {
            super(itemView);

            poster = itemView.findViewById(R.id.movieImage);
            title  = itemView.findViewById(R.id.movieTitle);
            review   = itemView.findViewById(R.id.review);
            ratingBar = itemView.findViewById(R.id.ratingBar3);
            editButton = itemView.findViewById(R.id.editButton);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }
}
