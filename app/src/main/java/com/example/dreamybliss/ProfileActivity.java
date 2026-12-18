package com.example.dreamybliss;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView txtName = findViewById(R.id.txtProfileName);
        TextView txtEmail = findViewById(R.id.txtProfileEmail);

        Button btnLogout = findViewById(R.id.btnLogout);
        ImageButton btnBack = findViewById(R.id.btnProfileBack);

        SharedPreferences preferences =
                getSharedPreferences("DreamyBlissPrefs", MODE_PRIVATE);

        txtName.setText(
                preferences.getString("name", "Dessert Lover")
        );

        txtEmail.setText(
                preferences.getString("email", "Welcome to Dreamy Bliss")
        );

        btnBack.setOnClickListener(v -> finish());

        btnLogout.setOnClickListener(v -> {
            preferences.edit()
                    .putBoolean("loggedIn", false)
                    .apply();

            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}