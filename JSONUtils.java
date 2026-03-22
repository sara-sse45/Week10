package com.example.moviedb;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.util.ArrayList;

/**
 * Utility class for loading and parsing JSON
 */
public class JSONUtils {

    /**
     * Reads movies.json and converts it into Movie objects
     */
    public static ArrayList<Movie> loadMovies(Context context) {

        ArrayList<Movie> movies = new ArrayList<>();

        try {
            // Open JSON file from assets folder
            InputStream is = context.getAssets().open("movies.json");

            // Read file into byte array
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            // Convert byte array to string
            String json = new String(buffer, "UTF-8");

            // Convert string into JSON array
            JSONArray array = new JSONArray(json);

            // Loop through each object
            for (int i = 0; i < array.length(); i++) {

                try {
                    JSONObject obj = array.getJSONObject(i);

                    // Get values with default fallback
                    String title = obj.optString("title", "Unknown Title");
                    String genre = obj.optString("genre", "Unknown Genre");
                    String poster = obj.optString("poster", "default_poster");

                    int year = 0;

                    // Handle invalid year formats
                    try {
                        year = obj.getInt("year");
                        if (year < 0) year = 0;
                    } catch (Exception e) {
                        Log.e("JSON_ERROR", "Invalid year format");
                    }

                    // Handle empty or null title
                    if (title.equals("null") || title.trim().isEmpty()) {
                        title = "Unknown Title";
                    }

                    // Add movie to list
                    movies.add(new Movie(title, year, genre, poster));

                } catch (Exception e) {
                    // Invalid object
                    Log.e("JSON_ERROR", "Invalid movie object");
                }
            }

        } catch (Exception e) {
            // File not found or error reading file
            Log.e("FILE_ERROR", "movies.json not found or unreadable");
        }

        return movies;
    }
}