
        package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fleuntlyenglish.database.AppDatabase;
import com.example.fleuntlyenglish.models.Favorite;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LessonActivity extends AppCompatActivity {

    private LinearLayout layout;
    private EditText[] answerFields;
    private TextView resultText;

    private String lessonTitle;
    private String level;

    private AppDatabase database;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        lessonTitle = getIntent().getStringExtra("LESSON_TITLE");
        level = getIntent().getStringExtra("LEVEL");

        if (lessonTitle == null) {
            lessonTitle = "Introduction";
        }

        if (level == null) {
            level = "A1";
        }

        database = AppDatabase.getDatabase(getApplicationContext());

        ScrollView scrollView = new ScrollView(this);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText(lessonTitle + " - " + level);
        title.setTextSize(24);
        title.setTextColor(Color.BLACK);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);

        layout.addView(title);

        // Add to Favorites button
        if (!lessonTitle.contains("Exercises")) {

            Button favoriteButton = new Button(this);
            favoriteButton.setText("⭐ Add to Favorites");

            favoriteButton.setOnClickListener(v -> saveFavorite());

            layout.addView(favoriteButton);
        }

        if (lessonTitle.contains("Exercises")) {

            showExercises(level);

        } else {

            TextView lessonContent = new TextView(this);
            lessonContent.setText(getLessonContent(level, lessonTitle));
            lessonContent.setTextSize(18);
            lessonContent.setTextColor(Color.DKGRAY);
            lessonContent.setLineSpacing(8, 1);

            layout.addView(lessonContent);
        }

        Button backButton = new Button(this);
        backButton.setText("Back to Lessons");
        backButton.setOnClickListener(v -> finish());

        layout.addView(backButton);

        scrollView.addView(layout);

        setContentView(scrollView);
    }

    // LESSON CONTENT

    private String getLessonContent(String level, String lessonTitle) {

        if (level.equals("A1")) {

            if (lessonTitle.contains("Introduction")) {
                return "Welcome to English!\n\n"
                        + "In this lesson, you will learn basic greetings.\n\n"
                        + "Hello = مرحبا\n"
                        + "Good morning = صباح الخير\n"
                        + "Good evening = مساء الخير\n"
                        + "Goodbye = إلى اللقاء\n\n"
                        + "Examples:\n"
                        + "Hello, my name is Sara.\n"
                        + "Good morning, how are you?\n\n"
                        + "Practice: Introduce yourself in English.";
            }

            if (lessonTitle.contains("Vocabulary")) {
                return "Basic English Vocabulary\n\n"
                        + "Book = كتاب\n"

                + "Pen = قلم\n"
                        + "School = مدرسة\n"
                        + "House = منزل\n"
                        + "Friend = صديق\n"
                        + "Water = ماء\n\n"
                        + "Try to memorize these words.";
            }

            if (lessonTitle.contains("Grammar")) {
                return "Basic Grammar: Verb To Be\n\n"
                        + "I am\n"
                        + "You are\n"
                        + "He is\n"
                        + "She is\n"
                        + "We are\n"
                        + "They are\n\n"
                        + "Examples:\n"
                        + "I am a student.\n"
                        + "She is happy.\n"
                        + "They are friends.";
            }
        }

        if (level.equals("A2")) {

            if (lessonTitle.contains("Introduction")) {
                return "Daily Life and Activities\n\n"
                        + "We use English to talk about our daily routine.\n\n"
                        + "I wake up at 7 o'clock.\n"
                        + "I have breakfast.\n"
                        + "I go to school.\n"
                        + "I study English every day.\n\n"
                        + "Practice: Describe your daily routine.";
            }

            if (lessonTitle.contains("Vocabulary")) {
                return "Daily Routine Vocabulary\n\n"
                        + "Wake up = يستيقظ\n"
                        + "Breakfast = فطور\n"
                        + "Work = عمل\n"
                        + "Study = يدرس\n"
                        + "Usually = عادة\n"
                        + "Sometimes = أحيانا\n\n"
                        + "Use these words in sentences.";
            }

            if (lessonTitle.contains("Grammar")) {
                return "Grammar: Past Simple\n\n"
                        + "We use Past Simple for finished actions.\n\n"
                        + "I played football yesterday.\n"
                        + "She visited her friend.\n"
                        + "They watched a movie.\n\n"
                        + "Negative:\n"
                        + "I did not play.\n\n"
                        + "Question:\n"
                        + "Did you study yesterday?";
            }
        }

        if (level.equals("B1")) {

            if (lessonTitle.contains("Introduction")) {
                return "English for Travel\n\n"
                        + "Traveling helps us discover new cultures.\n\n"
                        + "At the airport:\n"
                        + "Where is the departure gate?\n"
                        + "I have a reservation.\n"
                        + "Could you help me, please?\n\n"
                        + "Practice: Describe your last trip.";
            }

            if (lessonTitle.contains("Vocabulary")) {
                return "Travel Vocabulary\n\n"
                        + "Journey = رحلة\n"
                        + "Destination = وجهة\n"
                        + "Accommodation = إقامة\n"
                        + "Reservation = حجز\n"
                        + "Departure = مغادرة\n"
                        + "Experience = تجربة\n\n"
                        + "Try to use these words in sentences.";
            }

            if (lessonTitle.contains("Grammar")) {
                return "Grammar: Present Perfect\n\n"
                        + "Structure:\n"
                        + "Have / Has + Past Participle\n\n"
                        + "I have visited Paris.\n"
                        + "She has finished her work.\n"
                        + "They have studied English.\n\n"
                        + "Conditionals:\n"
                        + "If it rains, I will stay home.";
            }
        }

        if (level.equals("B2")) {


            if (lessonTitle.contains("Introduction")) {
                return "Expressing Opinions and Discussion\n\n"
                        + "English is important for communication.\n\n"
                        + "In my opinion...\n"
                        + "I strongly believe that...\n"
                        + "On the other hand...\n"
                        + "I completely agree.\n"
                        + "I partly disagree.\n\n"
                        + "Practice: Discuss the importance of education.";
            }

            if (lessonTitle.contains("Vocabulary")) {
                return "Advanced English Vocabulary\n\n"
                        + "Achievement = إنجاز\n"
                        + "Environment = بيئة\n"
                        + "Opportunity = فرصة\n"
                        + "Development = تطور\n"
                        + "Challenge = تحدي\n"
                        + "Responsibility = مسؤولية\n\n"
                        + "Use these words in advanced sentences.";
            }

            if (lessonTitle.contains("Grammar")) {
                return "Advanced Grammar\n\n"
                        + "Passive Voice:\n"
                        + "The book was written by the author.\n\n"
                        + "Reported Speech:\n"
                        + "She said that she was happy.\n\n"
                        + "Prepositions:\n"
                        + "He is interested in learning English.";
            }
        }

        return "Lesson content is not available.";
    }

    // EXERCISES

    private void showExercises(String level) {

        String[] questions;
        String[] correctAnswers;

        switch (level) {

            case "A1":

                questions = new String[]{
                        "1. Complete: I ___ a student.",
                        "2. Translate into English: مرحبا",
                        "3. Complete: She ___ happy.",
                        "4. Translate into English: كتاب"
                };

                correctAnswers = new String[]{
                        "am", "hello", "is", "book"
                };

                break;

            case "A2":

                questions = new String[]{
                        "1. Yesterday, I ___ football. (play)",
                        "2. Complete: She ___ to school every day. (go)",
                        "3. Complete: They ___ watching TV. (are)",
                        "4. Translate into English: فطور"
                };

                correctAnswers = new String[]{
                        "played", "goes", "are", "breakfast"
                };

                break;

            case "B1":

                questions = new String[]{
                        "1. I have ___ my homework. (finish)",
                        "2. She has ___ to London. (be)",
                        "3. If it rains, I ___ stay home.",
                        "4. Translate into English: رحلة"
                };

                correctAnswers = new String[]{
                        "finished", "been", "will", "journey"
                };

                break;

            default:

                questions = new String[]{
                        "1. The book ___ written by the author.",
                        "2. She said that she ___ happy. (was)",
                        "3. He is interested ___ learning English.",
                        "4. Translate into English: مسؤولية"
                };

                correctAnswers = new String[]{
                        "was", "was", "in", "responsibility"
                };

                break;
        }

        TextView instruction = new TextView(this);
        instruction.setText("Answer the following questions:");
        instruction.setTextSize(18);
        instruction.setTextColor(Color.DKGRAY);
        instruction.setPadding(0, 10, 0, 20);

        layout.addView(instruction);

        answerFields = new EditText[questions.length];

        for (int i = 0; i < questions.length; i++) {


            TextView question = new TextView(this);
            question.setText(questions[i]);
            question.setTextSize(17);
            question.setTextColor(Color.BLACK);
            question.setPadding(0, 15, 0, 5);

            EditText answer = new EditText(this);
            answer.setHint("Write your answer here");
            answer.setSingleLine(true);

            answerFields[i] = answer;

            layout.addView(question);
            layout.addView(answer);
        }

        Button checkButton = new Button(this);
        checkButton.setText("Check Answers");

        resultText = new TextView(this);
        resultText.setTextSize(18);
        resultText.setPadding(0, 20, 0, 20);

        layout.addView(checkButton);
        layout.addView(resultText);

        checkButton.setOnClickListener(v -> {

            int score = 0;

            for (int i = 0; i < answerFields.length; i++) {

                String userAnswer = answerFields[i]
                        .getText().toString().trim()
                        .toLowerCase();

                if (userAnswer.equals(correctAnswers[i].toLowerCase())) {
                    score++;
                }
            }

            resultText.setText(
                    "Your score: " + score + " / " + questions.length
            );

            if (score == questions.length) {
                resultText.append("\nExcellent! All answers are correct.");
            } else {
                resultText.append("\nTry again and improve your score!");
            }
        });
    }

    // SAVE LESSON TO FAVORITES

    private void saveFavorite() {

        String email = getSharedPreferences(
                "FluentlyEnglish", MODE_PRIVATE
        ).getString("USER_EMAIL", null);

        if (email == null) {

            Toast.makeText(this,
                    "Please login first.",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        String content = getLessonContent(level, lessonTitle);

        String type = lessonTitle.contains("Vocabulary")
                ? "Vocabulary" : "Lesson";

        executor.execute(() -> {

            try {

                Favorite existing = database.favoriteDao()
                        .getFavoriteByTitle(email, lessonTitle);

                if (existing == null) {

                    Favorite favorite = new Favorite(
                            email,
                            lessonTitle,
                            content,
                            type,
                            System.currentTimeMillis()
                    );

                    database.favoriteDao().insertFavorite(favorite);

                    runOnUiThread(() ->
                            Toast.makeText(this,
                                    "Added to Favorites ⭐",
                                    Toast.LENGTH_SHORT).show()
                    );

                } else {

                    runOnUiThread(() ->
                            Toast.makeText(this,
                                    "Already in Favorites!",
                                    Toast.LENGTH_SHORT).show()
                    );
                }

            } catch (Exception e) {

                runOnUiThread(() ->
                        Toast.makeText(this,
                                "Unable to save favorite.",
                                Toast.LENGTH_SHORT).show()
                );
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}