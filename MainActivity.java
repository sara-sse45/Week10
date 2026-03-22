package com.example.moviedb;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/**
 * Main activity of the app
 * Sets up RecyclerView and loads data
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set UI layout
        setContentView(R.layout.activity_main);

        // Get RecyclerView from layout
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        // Set layout manager (vertical list)
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Load movies from JSON
        ArrayList<Movie> movies = JSONUtils.loadMovies(this);

        // Show error if list is empty
        if (movies.isEmpty()) {
            Toast.makeText(this, "Error loading movies", Toast.LENGTH_LONG).show();
        }

        // Set adapter
        MovieAdapter adapter = new MovieAdapter(movies);
        recyclerView.setAdapter(adapter);
    }
}