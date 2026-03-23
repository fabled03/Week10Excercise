package com.example.week10excercise;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView movieRecyclerView;
    private MovieAdapter adapter;
    private List<Movie> movies = new ArrayList<>();
    private TextView errorTextView; // To show user-friendly error messages

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        movieRecyclerView = findViewById(R.id.movieRecyclerView);
        errorTextView = findViewById(R.id.errorTextView);

        setupRecyclerView();
        loadMovieData();
    }

    private void setupRecyclerView() {
        adapter = new MovieAdapter(movies);
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        movieRecyclerView.setAdapter(adapter);
    }

    private void loadMovieData() {
        try {
            // Load and parse data using JsonUtils
            List<Movie> loadedMovies = JSONUtility.loadMoviesFromJson(this);

            if (loadedMovies.isEmpty()) {
                showError("No movie data found or file is empty.");
            } else {
                movies.clear();
                movies.addAll(loadedMovies);
                adapter.notifyDataSetChanged();
                errorTextView.setVisibility(View.GONE); // Hide error if successful
            }
        } catch (Exception e) {
            showError("A critical error occurred while loading data.");
        }
    }

    private void showError(String message) {
        // Requirement #4: Show user-friendly error messages
        if (errorTextView != null) {
            errorTextView.setVisibility(View.VISIBLE);
            errorTextView.setText(message);
        }
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
