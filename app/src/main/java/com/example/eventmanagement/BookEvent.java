package com.example.eventmanagement;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookEvent extends AppCompatActivity {

    private EditText phoneInput;
    private Button gpayButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_event);

        phoneInput = findViewById(R.id.editTextPhone);
        gpayButton = findViewById(R.id.button3); // Use the correct ID for your button

        gpayButton.setOnClickListener(v -> {
            String phoneNumber = phoneInput.getText().toString().trim();
            if (TextUtils.isEmpty(phoneNumber)) {
                Toast.makeText(BookEvent.this, "Please enter a phone number", Toast.LENGTH_SHORT).show();
            } else {
               Intent in = new Intent(BookEvent.this, Payment.class);
               startActivity(in);
            }
        });
    }


    }

