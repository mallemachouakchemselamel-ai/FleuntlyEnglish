        package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import com.example.fleuntlyenglish.database.AppDatabase;
import com.example.fleuntlyenglish.models.QuizResult;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuizTitle, tvQuestionNumber;
    private TextView tvQuestion, tvFeedback;
    private RadioGroup rgOptions;
    private Button btnNext;

    private ArrayList<Question> questions;
    private int currentQuestion = 0;
    private int score = 0;
    private String level;
    private AppDatabase database;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private String learnerEmail;
    private boolean resultSaved = false;

    static class Question {
        String text;
        String[] options;
        int correctAnswer;

        Question(String text, String[] options, int correctAnswer) {
            this.text = text;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);
        database = AppDatabase.getDatabase(getApplicationContext());

        learnerEmail = getSharedPreferences(
                "FluentlyEnglish", MODE_PRIVATE
        ).getString("USER_EMAIL", null);

        tvQuizTitle = findViewById(R.id.tvQuizTitle);
        tvQuestionNumber = findViewById(R.id.tvQuestionNumber);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvFeedback = findViewById(R.id.tvFeedback);
        rgOptions = findViewById(R.id.rgOptions);
        btnNext = findViewById(R.id.btnNext);

        level = getIntent().getStringExtra("LEVEL");

        if (level == null) {
            level = "A1";
        }

        tvQuizTitle.setText("English Quiz - " + level);

        loadQuestions();
        showQuestion();

        btnNext.setOnClickListener(v -> checkAnswer());
    }

    private void loadQuestions() {
        questions = new ArrayList<>();

        switch (level) {

            case "A1":
                addQuestion("What is the meaning of Hello?",
                        new String[]{"Goodbye", "مرحبا", "Thank you", "Please"}, 1);
                addQuestion("Complete: I ___ a student.",
                        new String[]{"am", "is", "are", "be"}, 0);
                addQuestion("What is the plural of Book?",
                        new String[]{"Bookes", "Book", "Books", "Booking"}, 2);
                addQuestion("Complete: She ___ happy.",
                        new String[]{"am", "are", "is", "be"}, 2);
                addQuestion("What is the meaning of Apple?",
                        new String[]{"تفاحة", "مدرسة", "قلم", "كتاب"}, 0);
                break;

            case "A2":
                addQuestion("Choose the correct sentence.",
                        new String[]{"She go to school.", "She goes to school.", "She going school.", "She gone school."}, 1);
                addQuestion("What is the past of Go?",
                        new String[]{"Goed", "Going", "Went", "Goes"}, 2);
                addQuestion("Complete: There ___ two books.",
                        new String[]{"is", "are", "am", "be"}, 1);
                addQuestion("Choose the opposite of Big.",
                        new String[]{"Tall", "Small", "Long", "Large"}, 1);
                addQuestion("Complete: I have lived here ___ 2020.",
                        new String[]{"for", "since", "at", "on"}, 1);
                break;

            case "B1":
                addQuestion("Choose the correct form: If I study, I ___ pass.",
                        new String[]{"will", "would", "was", "have"}, 0);
                addQuestion("What is the meaning of Although?",
                        new String[]{"Because", "Despite the fact that", "Therefore", "Unless"}, 1);
                addQuestion("Complete: She has worked here ___ five years.",
                        new String[]{"since", "during", "for", "from"}, 2);


                addQuestion("Choose the correct passive sentence.",
                        new String[]{"The book wrote.", "The book was written.", "The book writing.", "The book write."}, 1);
                addQuestion("What is the opposite of Increase?",
                        new String[]{"Improve", "Reduce", "Develop", "Grow"}, 1);
                break;

            case "B2":
                addQuestion("Choose the correct sentence.",
                        new String[]{"If I had known, I would have helped.", "If I know, I helped.", "If I knew, I will helped.", "If I known, I help."}, 0);
                addQuestion("What does Nevertheless mean?",
                        new String[]{"However", "Because", "For example", "In addition"}, 0);
                addQuestion("Complete: She suggested ___ earlier.",
                        new String[]{"leave", "to leave", "leaving", "left"}, 2);
                addQuestion("Choose the correct word: The results were ___.",
                        new String[]{"significance", "significantly", "significant", "signify"}, 2);
                addQuestion("What is a synonym of Essential?",
                        new String[]{"Unnecessary", "Optional", "Necessary", "Unusual"}, 2);
                break;

            default:
                level = "A1";
                loadQuestions();
                break;
        }
    }

    private void addQuestion(String text, String[] options, int correctAnswer) {
        questions.add(new Question(text, options, correctAnswer));
    }

    private void showQuestion() {
        Question question = questions.get(currentQuestion);

        tvQuestionNumber.setText(
                "Question " + (currentQuestion + 1) + " / " + questions.size()
        );

        tvQuestion.setText(question.text);
        tvFeedback.setText("");
        rgOptions.clearCheck();
        rgOptions.removeAllViews();

        for (int i = 0; i < question.options.length; i++) {
            RadioButton radioButton = new RadioButton(this);
            radioButton.setText(question.options[i]);
            radioButton.setTextSize(18);
            radioButton.setId(i + 1);
            radioButton.setPadding(8, 16, 8, 16);

            rgOptions.addView(radioButton);
        }

        btnNext.setText(
                currentQuestion == questions.size() - 1
                        ? "Finish Quiz" : "Next Question"
        );
    }

    private void checkAnswer() {
        int selectedId = rgOptions.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Please select an answer.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedAnswer = selectedId - 1;

        if (selectedAnswer == questions.get(currentQuestion).correctAnswer) {
            score++;
        }

        currentQuestion++;

        if (currentQuestion < questions.size()) {
            showQuestion();
        } else {
            showResult();
        }
    }

    private void showResult() {
        tvQuestionNumber.setText("Quiz Completed!");

        tvQuestion.setText(
                "Your Score: " + score + " / " + questions.size()
        );

        rgOptions.removeAllViews();

        String message;

        if (score >= 4) {
            message = "Excellent work!";
        } else if (score >= 3) {
            message = "Good job! Keep practicing.";
        } else {
            message = "Keep learning and try again!";
        }

        tvFeedback.setText(message);
        tvFeedback.setGravity(Gravity.CENTER);
        tvFeedback.setTextSize(20);

        btnNext.setText("Back");

        if (!resultSaved && learnerEmail != null) {
            resultSaved = true;
            btnNext.setEnabled(false);
            tvFeedback.setText(message + "\nSaving your result...");

            executor.execute(() -> {
                try {
                    QuizResult result = new QuizResult(
                            learnerEmail,
                            level,
                            score,
                            questions.size(),
                            System.currentTimeMillis()
                    );

                    database.quizResultDao().insertResult(result);

                    runOnUiThread(() -> {
                        tvFeedback.setText(message + "\nResult saved!");
                        btnNext.setEnabled(true);
                    });

                } catch (Exception e) {
                    android.util.Log.e("QuizActivity",
                            "Failed to save quiz result", e);

                    runOnUiThread(() -> {
                        tvFeedback.setText(message + "\nCould not save result.");
                        btnNext.setEnabled(true);
                    });
                }
            });

        } else {
            tvFeedback.setText(message + "\nNo logged-in account found.");
        }

        btnNext.setOnClickListener(v -> finish());
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}