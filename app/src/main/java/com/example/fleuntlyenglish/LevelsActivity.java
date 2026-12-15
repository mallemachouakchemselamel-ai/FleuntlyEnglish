package com.example.fleuntlyenglish;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LevelsActivity extends AppCompatActivity {

    Button btnA1, btnA2, btnB1, btnB2, btnMyProfile, btnFavorites;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_levels);

        btnA1 = findViewById(R.id.btnA1);
        btnA2 = findViewById(R.id.btnA2);
        btnB1 = findViewById(R.id.btnB1);
        btnB2 = findViewById(R.id.btnB2);
        btnMyProfile = findViewById(R.id.btnMyProfile);
        btnFavorites = findViewById(R.id.btnFavorites);

        btnFavorites.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LevelsActivity.this,
                    FavoritesActivity.class
            );
            startActivity(intent);
        });

        btnA1.setOnClickListener(v -> openLessons("A1"));
        btnA2.setOnClickListener(v -> openLessons("A2"));
        btnB1.setOnClickListener(v -> openLessons("B1"));
        btnB2.setOnClickListener(v -> openLessons("B2"));

        btnMyProfile.setOnClickListener(v -> openProfile());
    }

    private void openLessons(String level) {
        Intent intent = new Intent(this, LessonsActivity.class);
        intent.putExtra("LEVEL", level);
        startActivity(intent);
    }

    private void openProfile() {
        Intent intent = new Intent(this, ProfileActivity.class);

        intent.putExtra("name", getIntent().getStringExtra("name"));
        intent.putExtra("email", getIntent().getStringExtra("email"));
        intent.putExtra("age", getIntent().getIntExtra("age", 0));
        intent.putExtra("level", getIntent().getStringExtra("level"));

        startActivity(intent);
    }
}