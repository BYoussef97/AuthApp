package com.example.authapp;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        DatabaseHelper db = new DatabaseHelper(this);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        EditText etConfirm = findViewById(R.id.etConfirm);

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim().toLowerCase();
            String password = etPassword.getText().toString();

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Email invalide");
            } else if (password.length() < 8) {
                etPassword.setError("8 caractères minimum");
            } else if (!password.equals(etConfirm.getText().toString())) {
                etConfirm.setError("Mots de passe différents");
            } else if (db.register(email, password)) {
                Toast.makeText(this, "Compte créé", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                etEmail.setError("Email déjà utilisé");
            }
        });
    }
}
