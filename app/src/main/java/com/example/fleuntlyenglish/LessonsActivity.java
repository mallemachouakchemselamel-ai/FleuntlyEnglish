package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Button;
import android.content.Intent;
import android.graphics.Color;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LessonsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        final String level = getIntent().getStringExtra("LEVEL") == null
                ? "A1"
                : getIntent().getStringExtra("LEVEL");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("English Lessons - " + level);
        title.setTextSize(24);
        title.setTextColor(Color.BLACK);
        title.setPadding(0, 20, 0, 30);

        layout.addView(title);

        String[] lessonTitles = {
                "Lesson 1: Introduction",
                "Lesson 2: Vocabulary",
                "Lesson 3: Grammar",
                "Lesson 4: Exercises"
        };

        for (String lessonTitle : lessonTitles) {

            TextView lesson = new TextView(this);
            lesson.setText(lessonTitle);
            lesson.setTextSize(18);
            lesson.setPadding(15, 20, 15, 20);
            lesson.setClickable(true);

            lesson.setOnClickListener(v -> {
                Intent intent = new Intent(
                        LessonsActivity.this,
                        LessonActivity.class
                );

                intent.putExtra("LESSON_TITLE", lessonTitle);
                intent.putExtra("LEVEL", level);
                startActivity(intent);
            });

            layout.addView(lesson);
        }

// Start Quiz Button
        Button btnQuiz = new Button(this);
        btnQuiz.setText("Start Quiz");
        btnQuiz.setTextSize(18);

        layout.addView(btnQuiz);

        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LessonsActivity.this,
                    QuizActivity.class
            );

            intent.putExtra("LEVEL", level);
            startActivity(intent);
        });

        setContentView(layout);
    }
}