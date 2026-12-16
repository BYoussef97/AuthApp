package com.example.authapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ken deja connecté, temchi direct lel Home
        if (getSharedPreferences("session", MODE_PRIVATE).contains("email")) {
            openHome();
            return;
        }
        setContentView(R.layout.activity_login);

        DatabaseHelper db = new DatabaseHelper(this);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim().toLowerCase();
            String password = etPassword.getText().toString();

            if (db.login(email, password)) {
                getSharedPreferences("session", MODE_PRIVATE)
                        .edit().putString("email", email).apply();
                openHome();
            } else {
                Toast.makeText(this, "Email ou mot de passe incorrect",
                        Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnGoRegister).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void openHome() {
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }
}
