package com.example.eventmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.eventmanagement.DashBoard;
import com.example.eventmanagement.R;
import com.example.eventmanagement.Sign_up;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class Login extends AppCompatActivity {
    Button lgn;
    FirebaseFirestore fdb;
    EditText e1, e2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        fdb = FirebaseFirestore.getInstance();
        e1 = findViewById(R.id.editTextTextEmailAddress);
        e2 = findViewById(R.id.editTextTextPassword);
        lgn = findViewById(R.id.button);

        lgn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });
    }

    private void loginUser() {
        final String email = e1.getText().toString().trim();
        final String password = e2.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            Toast.makeText(Login.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        fdb.collection("users").document(email).get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                DocumentSnapshot document = task.getResult();
                if (document.exists()) {
                    String savedPassword = document.getString("Password");
                    if (savedPassword != null && savedPassword.equals(password)) {
                        // Password matches, login successful
                        Toast.makeText(Login.this, "Login successful", Toast.LENGTH_SHORT).show();
                        Intent in = new Intent(Login.this, DashBoard.class);
                        startActivity(in);
                        finish(); // Close login activity
                    } else {
                        // Password does not match
                        Toast.makeText(Login.this, "Invalid email or password", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // User document does not exist
                    Toast.makeText(Login.this, "User not found", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Error retrieving user document
                Toast.makeText(Login.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void acc(View view) {
        Intent in = new Intent(Login.this, Sign_up.class);
        startActivity(in);
    }

    public void login(MenuItem item) {
        Intent in = new Intent(Login.this,Login.class);
        startActivity(in);
    }

    public void Admin(MenuItem item) {
        Intent in = new Intent(Login.this,Adminlogin.class);
        startActivity(in);
    }
}
