package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fleuntlyenglish.database.AppDatabase;
import com.example.fleuntlyenglish.models.Learner;
import com.example.fleuntlyenglish.utils.PasswordUtils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.content.Intent;

public class LoginActivity extends AppCompatActivity {

    private EditText etLoginEmail, etLoginPassword;
    private TextView tvLoginMessage;
    private Button btnLogin;

    private AppDatabase database;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etLoginEmail = findViewById(R.id.etLoginEmail);
        etLoginPassword = findViewById(R.id.etLoginPassword);
        tvLoginMessage = findViewById(R.id.tvLoginMessage);
        btnLogin = findViewById(R.id.btnLogin);

        database = AppDatabase.getDatabase(getApplicationContext());

        btnLogin.setOnClickListener(v -> loginLearner());
    }

    private void loginLearner() {
        String email = etLoginEmail.getText().toString()
                .trim().toLowerCase();

        String password = etLoginPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            tvLoginMessage.setText("Please complete all fields.");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tvLoginMessage.setText("Invalid email address.");
            return;
        }

        btnLogin.setEnabled(false);
        tvLoginMessage.setText("Checking account...");

        executor.execute(() -> {
            try {
                Learner learner =
                        database.learnerDao().getLearnerByEmail(email);

                boolean valid = learner != null &&
                        PasswordUtils.hashPassword(
                                password,
                                learner.getPasswordSalt()
                        ).equals(learner.getPasswordHash());

                runOnUiThread(() -> {
                    btnLogin.setEnabled(true);

                    if (valid) {
                        getSharedPreferences("FluentlyEnglish", MODE_PRIVATE)
                                .edit()
                                .putString("USER_EMAIL", learner.getEmail())
                                .apply();
                        Intent intent = new Intent(
                                LoginActivity.this,
                                LevelsActivity.class
                        );

                        intent.putExtra("name", learner.getName());
                        intent.putExtra("email", learner.getEmail());
                        intent.putExtra("age", learner.getAge());
                        intent.putExtra("level", learner.getLevel());

                        startActivity(intent);
                        finish();

                    } else {
                        tvLoginMessage.setText(
                                "Incorrect email or password."
                        );
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnLogin.setEnabled(true);
                    tvLoginMessage.setText(
                            "Login failed. Please try again."
                    );
                });
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}