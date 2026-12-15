package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fleuntlyenglish.database.AppDatabase;
import com.example.fleuntlyenglish.models.QuizResult;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProgressActivity extends AppCompatActivity {

    private TextView tvProgress;
    private AppDatabase database;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        tvProgress = findViewById(R.id.tvProgress);
        database = AppDatabase.getDatabase(getApplicationContext());

        String email = getSharedPreferences(
                "FluentlyEnglish", MODE_PRIVATE
        ).getString("USER_EMAIL", null);

        if (email == null) {
            tvProgress.setText("Please login first.");
            return;
        }

        loadProgress(email);
    }

    private void loadProgress(String email) {
        executor.execute(() -> {
            List<QuizResult> results =
                    database.quizResultDao().getResultsByEmail(email);

            StringBuilder report = new StringBuilder();

            if (results.isEmpty()) {
                report.append("No quiz results yet.");
            } else {
                report.append("Your Quiz History\n\n");

                for (QuizResult result : results) {
                    report.append("Level: ")
                            .append(result.getLevel())
                            .append("\n");

                    report.append("Score: ")
                            .append(result.getScore())
                            .append(" / ")
                            .append(result.getTotalQuestions())
                            .append("\n");

                    String date = new SimpleDateFormat(
                            "dd/MM/yyyy HH:mm",
                            Locale.getDefault()
                    ).format(new Date(result.getCompletedAt()));

                    report.append("Date: ")
                            .append(date)
                            .append("\n\n");
                }
            }

            runOnUiThread(() ->
                    tvProgress.setText(report.toString())
            );
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}