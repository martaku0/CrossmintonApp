package com.example.crossmintonapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    private boolean isLoginMode = true;

    private TextView authTitle, switchAuthText;
    private EditText usernameEditText, passwordEditText, confirmPasswordEditText;
    private Button actionButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        authTitle = findViewById(R.id.authTitle);
        switchAuthText = findViewById(R.id.switchAuthText);
        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        confirmPasswordEditText = findViewById(R.id.confirmPasswordEditText);
        actionButton = findViewById(R.id.actionButton);

        switchAuthText.setOnClickListener(v -> toggleAuthMode());
        actionButton.setOnClickListener(v -> handleAction());
    }

    private void toggleAuthMode() {
        if (isLoginMode) {
            isLoginMode = false;
            authTitle.setText("Sign Up");
            actionButton.setText("Sign Up");
            switchAuthText.setText("Already have an account? Log In");
            confirmPasswordEditText.setVisibility(View.VISIBLE);
        } else {
            isLoginMode = true;
            authTitle.setText("Log In");
            actionButton.setText("Log In");
            switchAuthText.setText("Don't have an account? Sign Up");
            confirmPasswordEditText.setVisibility(View.GONE);
        }
    }

    private void handleAction() {
        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isLoginMode) {
            String confirmPassword = confirmPasswordEditText.getText().toString().trim();
            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }
            // TODO: logika rejestracji
            Toast.makeText(this, "Sign Up successful (mock)", Toast.LENGTH_SHORT).show();
        } else {
            // TODO: logika logowania
            Toast.makeText(this, "Log In successful (mock)", Toast.LENGTH_SHORT).show();
        }

        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}