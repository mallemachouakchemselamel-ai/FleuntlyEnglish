package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fleuntlyenglish.database.AppDatabase;
import com.example.fleuntlyenglish.models.Learner;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileName;
    private TextView tvProfileEmail;
    private TextView tvProfileAge;
    private TextView tvProfileLevel;

    private Button btnMyProgress;

    private AppDatabase database;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_profile);

        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        tvProfileAge = findViewById(R.id.tvProfileAge);
        tvProfileLevel = findViewById(R.id.tvProfileLevel);

        btnMyProgress = findViewById(R.id.btnMyProgress);

        database = AppDatabase.getDatabase(getApplicationContext());

        String email = getSharedPreferences(
                "FluentlyEnglish",
                MODE_PRIVATE
        ).getString("USER_EMAIL", null);

        if (email != null) {
            loadProfile(email);
        } else {
            tvProfileName.setText("User not found");
            tvProfileEmail.setText("Email: unavailable");
            tvProfileAge.setText("Age: unavailable");
            tvProfileLevel.setText("Level: unavailable");
        }

        btnMyProgress.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ProfileActivity.this,
                    ProgressActivity.class
            );
            startActivity(intent);
        });
    }

    private void loadProfile(String email) {

        executor.execute(() -> {

            Learner learner =
                    database.learnerDao().getLearnerByEmail(email);

            runOnUiThread(() -> {

                if (learner != null) {
                    tvProfileName.setText(
                            "Name: " + learner.getName()
                    );

                    tvProfileEmail.setText(
                            "Email: " + learner.getEmail()
                    );

                    tvProfileAge.setText(
                            "Age: " + learner.getAge()
                    );

                    tvProfileLevel.setText(
                            "Level: " + learner.getLevel()
                    );
                } else {
                    tvProfileName.setText("User not found");
                }
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}