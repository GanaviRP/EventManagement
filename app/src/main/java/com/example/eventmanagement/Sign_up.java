package com.example.eventmanagement;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.auth.User;

import java.util.HashMap;
import java.util.Map;

public class Sign_up extends AppCompatActivity {
    Button b1;
    EditText e1,e2,e3,e4;
    FirebaseFirestore fdb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);
        b1=findViewById(R.id.button2);
        e1=findViewById(R.id.editTextText2);
        e2=findViewById(R.id.editTextText);
        e3=findViewById(R.id.editTextTextEmailAddress2);
        e4=findViewById(R.id.editTextTextPassword2);
        fdb=FirebaseFirestore.getInstance();
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveToFirebase();
            }


        });

    }
    private void saveToFirebase() {
        String Fname=e2.getText().toString();
        String Lname=e1.getText().toString();
        String Email=e3.getText().toString();
        String Password=e4.getText().toString();
        //User user = new User(Fname, Lname, Email, PhoneNo);
        Map<String, Object> user = new HashMap<>();
        user.put("FirstName", Fname);
        user.put("LastName", Lname);
        user.put("Email", Email);
        user.put("Password",Password);
        if (Fname.isEmpty() || Lname.isEmpty() || Email.isEmpty() || Password.isEmpty()) {
            Toast.makeText(Sign_up.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return; // Stop further execution if any field is empty
        }



        fdb.collection("users").document(Email).set(user).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        // Data has been successfully saved to Firestore
                        Toast.makeText(Sign_up.this, "User registered successfully", Toast.LENGTH_SHORT).show();
                        Intent in = new Intent(Sign_up.this,Login.class);
                        startActivity(in);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        // Handle the error if data could not be saved
                        Toast.makeText(Sign_up.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

}