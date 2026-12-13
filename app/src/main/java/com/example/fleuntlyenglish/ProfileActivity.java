package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileName;
    private TextView tvProfileEmail;
    private TextView tvProfileAge;
    private TextView tvProfileLevel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        tvProfileAge = findViewById(R.id.tvProfileAge);
        tvProfileLevel = findViewById(R.id.tvProfileLevel);

        String name = getIntent().getStringExtra("name");
        String email = getIntent().getStringExtra("email");
        int age = getIntent().getIntExtra("age", 0);
        String level = getIntent().getStringExtra("level");

        tvProfileName.setText("Full Name: " + name);
        tvProfileEmail.setText("Email: " + email);
        tvProfileAge.setText("Age: " + age);
        tvProfileLevel.setText("English Level: " + level);
    }
}