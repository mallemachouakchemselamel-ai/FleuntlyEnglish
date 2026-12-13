package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fleuntlyenglish.database.AppDatabase;
import com.example.fleuntlyenglish.models.Learner;
import com.example.fleuntlyenglish.utils.PasswordUtils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegisterAccountActivity extends AppCompatActivity {

    private EditText etName, etAge, etEmail, etPassword;
    private Spinner spLevel;
    private TextView tvRegisterMessage;
    private Button btnRegister;

    private AppDatabase database;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_register_account);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        spLevel = findViewById(R.id.spLevel);
        String[] levels = {
                "Select your level",
                "A1",
                "A2",
                "B1",
                "B2"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                levels
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spLevel.setAdapter(adapter);
        tvRegisterMessage = findViewById(R.id.tvRegisterMessage);
        btnRegister = findViewById(R.id.btnRegister);

        database = AppDatabase.getDatabase(getApplicationContext());

        btnRegister.setOnClickListener(v -> registerLearner());
    }

    private void registerLearner() {

        String name = etName.getText().toString().trim();
        String ageText = etAge.getText().toString().trim();
        String email = etEmail.getText().toString().trim().toLowerCase();
        String password = etPassword.getText().toString();

        if (name.isEmpty()||ageText.isEmpty()||
        email.isEmpty() || password.isEmpty()) {

            showMessage("Please complete all fields.");
            return;
        }

        if (spLevel.getSelectedItemPosition() == 0) {
            showMessage("Please select your English level.");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showMessage("Please enter a valid email address.");
            return;
        }

        int age;

        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid age.");
            return;
        }

        if (age < 5 || age > 120) {
            showMessage("Please enter an age between 5 and 120.");
            return;
        }

        if (password.length() < 8) {
            showMessage("Password must contain at least 8 characters.");
            return;
        }

        String level = spLevel.getSelectedItem().toString();

        btnRegister.setEnabled(false);
        showMessage("Creating your account...");

        executor.execute(() -> {

            try {
                String salt = PasswordUtils.generateSalt();

                String passwordHash =
                        PasswordUtils.hashPassword(password, salt);

                Learner learner = new Learner(
                        name,
                        age,
                        level,
                        email,
                        passwordHash,
                        salt
                );

                long result = database.learnerDao()
            .insertLearner(learner);

    runOnUiThread(() -> {

        btnRegister.setEnabled(true);

        if (result == -1) {
            showMessage("This email is already registered.");
        } else {
            showMessage("Account created successfully!");

            etName.setText("");
            etAge.setText("");
            etEmail.setText("");
            etPassword.setText("");

            spLevel.setSelection(0);
        }
    });

} catch (Exception e) {

runOnUiThread(() -> {
        btnRegister.setEnabled(true);
showMessage("Registration failed. Please try again.");
                });
                        }
                        });
                        }

private void showMessage(String message) {
    tvRegisterMessage.setText(message);
}

@Override
protected void onDestroy() {
    super.onDestroy();
    executor.shutdown();
}
}
