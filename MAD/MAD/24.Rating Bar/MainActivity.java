package com.example.a24ratingbar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private TextView tvRatingDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Handling Window Insets for edge-to-edge support
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initializing UI components
        ratingBar = findViewById(R.id.ratingBar);
        Button btnSubmit = findViewById(R.id.btnSubmit);
        tvRatingDisplay = findViewById(R.id.tvRatingDisplay);

        // Setting a listener for the Button click to display the rating
        btnSubmit.setOnClickListener(v -> {
            float ratingValue = ratingBar.getRating();
            String message = "Your Rating: " + ratingValue;
            tvRatingDisplay.setText(message);
            Toast.makeText(MainActivity.this, "Rating Submitted: " + ratingValue, Toast.LENGTH_SHORT).show();
        });

        // Updating the TextView in real-time when the rating changes
        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            String message = "Your Rating: " + rating;
            tvRatingDisplay.setText(message);
        });
    }
}
