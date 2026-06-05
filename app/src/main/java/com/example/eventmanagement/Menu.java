package com.example.eventmanagement;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

import java.util.Arrays;
import java.util.List;

public class Menu extends AppCompatActivity {

    private LinearLayout linearLayout;  // The parent LinearLayout to add content to

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);  // Ensure this is your layout with LinearLayout and ScrollView

        linearLayout = findViewById(R.id.linearLayout2);  // Ensure this ID matches the LinearLayout in the layout


    }


}
