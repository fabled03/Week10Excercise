package com.example.week10excercise;

import android.content.Context;
import org.json.*;
import java.io.*;
import java.util.*;

public class JSONUtility {

    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movieList = new ArrayList<>();
        try {
            // Read the file from assets
            InputStream is = context.getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, "UTF-8");

            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                try {
                    JSONObject obj = array.getJSONObject(i);

                    // Requirement: Handle missing fields and nulls
                    // optString returns null if key is missing or is the literal null
                    String title = obj.isNull("title") ? null : obj.optString("title", null);
                    String genre = obj.isNull("genre") ? null : obj.optString("genre", null);
                    String poster = obj.isNull("poster") ? null : obj.optString("poster", null);

                    // Specialized Year Handling for "2014", "1972.5", or "nineteen-ninety-four"
                    Integer year = null;
                    if (obj.has("year") && !obj.isNull("year")) {
                        try {
                            // attempt to parse whatever is there as a double then cast to int
                            year = (int) obj.getDouble("year");
                        } catch (JSONException e) {
                            // If it's a string like "nineteen-ninety-four", this catch triggers
                            year = null;
                        }
                    }

                    // Create object - The Movie constructor will handle final null-to-placeholder logic
                    movieList.add(new Movie(title, year, genre, poster));

                } catch (JSONException e) {
                    // Skips a single malformed object (like a missing comma or bracket)
                    handleJsonException(e);
                }
            }
        } catch (IOException | JSONException e) {
            // Handles total file failure (File not found or total JSON corruption)
            handleJsonException(e);
        }
        return movieList;
    }

    private static void handleJsonException(Exception e) {
        // Requirement #4: Log or show user-friendly error
        android.util.Log.e("JSON_ERROR", "Error parsing data: " + e.getMessage());
    }
}