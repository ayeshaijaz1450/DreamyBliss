
package com.example.dreamybliss;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword;
    private Button btnLogin;
    private TextView txtToggle;

    private boolean isSignUp = true;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        preferences = getSharedPreferences(
                "DreamyBlissPrefs", MODE_PRIVATE
        );

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtToggle = findViewById(R.id.txtToggle);

        updateScreen();

        btnLogin.setOnClickListener(v -> handleAuthentication());

        txtToggle.setOnClickListener(v -> {
            isSignUp = !isSignUp;
            updateScreen();
        });
    }

    private void updateScreen() {

        if (isSignUp) {
            etName.setVisibility(android.view.View.VISIBLE);
            btnLogin.setText("Create Account");
            txtToggle.setText("Already have an account? Log In");
        } else {
            etName.setVisibility(android.view.View.GONE);
            btnLogin.setText("Log In");
            txtToggle.setText("New here? Create an Account");
        }
    }

    private void handleAuthentication() {

        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (isSignUp && TextUtils.isEmpty(name)) {
            etName.setError("Enter your name");
            etName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email) ||
                !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            etEmail.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Password must contain at least 6 characters");
            etPassword.requestFocus();
            return;
        }

        if (isSignUp) {

            preferences.edit()
                    .putString("name", name)
                    .putString("email", email)
                    .putString("password", password)
                    .putBoolean("loggedIn", true)
                    .apply();

            Toast.makeText(
                    this,
                    "Account created successfully!",
                    Toast.LENGTH_SHORT
            ).show();

            openHome();

        } else {

            String savedEmail = preferences.getString("email", "");
            String savedPassword = preferences.getString("password", "");

            if (email.equals(savedEmail) &&
                    password.equals(savedPassword)) {

                preferences.edit()
                        .putBoolean("loggedIn", true)
                        .apply();

                Toast.makeText(
                        this,
                        "Welcome back!",
                        Toast.LENGTH_SHORT
                ).show();

                openHome();

            } else {
                Toast.makeText(
                        this,
                        "Incorrect email or password. Create an account first.",
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }

    private void openHome() {

        Intent intent = new Intent(
                LoginActivity.this,
                HomeActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }
}
