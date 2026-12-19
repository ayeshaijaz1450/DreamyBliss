package com.example.dreamybliss;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etEmail;
    private EditText etPassword;
    private Button btnLogin;
    private TextView txtToggle;

    private boolean isSignUp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtToggle = findViewById(R.id.txtToggle);

        updateUI();

        txtToggle.setOnClickListener(v -> {
            isSignUp = !isSignUp;
            updateUI();
        });

        btnLogin.setOnClickListener(v -> handleLoginOrSignUp());
    }

    private void updateUI() {
        if (isSignUp) {
            etName.setVisibility(View.VISIBLE);
            btnLogin.setText("Create Account");
            txtToggle.setText("Already have an account? Log In");
        } else {
            etName.setVisibility(View.GONE);
            btnLogin.setText("Log In");
            txtToggle.setText("Don't have an account? Sign Up");
        }
    }

    private void handleLoginOrSignUp() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (isSignUp && TextUtils.isEmpty(name)) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Please enter your password", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences preferences = getSharedPreferences("DreamyBlissPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();

        if (isSignUp || !TextUtils.isEmpty(name)) {
            editor.putString("name", name);
        } else if (!preferences.contains("name")) {
            editor.putString("name", "Dessert Lover");
        }

        editor.putString("email", email);
        editor.putBoolean("loggedIn", true);
        editor.apply();

        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
        startActivity(intent);
        finish();
    }
}
