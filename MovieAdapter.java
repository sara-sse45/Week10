package com.example.moviedb;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/**
 * Adapter for RecyclerView
 * Connects movie data to UI
 */
public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.ViewHolder> {

    private ArrayList<Movie> movieList;

    // Constructor
    public MovieAdapter(ArrayList<Movie> movieList) {
        this.movieList = movieList;
    }

    /**
     * ViewHolder holds item views
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, year, genre;

        public ViewHolder(View view) {
            super(view);

            // Connect XML views
            title = view.findViewById(R.id.title);
            year = view.findViewById(R.id.year);
            genre = view.findViewById(R.id.genre);
        }
    }

    // Create new item view
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.movie_item, parent, false);
        return new ViewHolder(view);
    }

    // Bind data to item
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Movie movie = movieList.get(position);

        holder.title.setText(movie.getTitle());
        holder.year.setText("Year: " + movie.getYear());
        holder.genre.setText("Genre: " + movie.getGenre());
    }

    // Total number of items
    @Override
    public int getItemCount() {
        return movieList.size();
    }
}