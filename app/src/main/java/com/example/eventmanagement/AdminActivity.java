package com.example.eventmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);  // Ensure this layout exists

        Button btnManageBookings = findViewById(R.id.btn_manage_bookings);
        Button btnManageEvents = findViewById(R.id.btn_manage_events);
        Button btnManageUsers = findViewById(R.id.btn_manage_users);  // Optional

        btnManageBookings.setOnClickListener(v -> {
            // Navigate to ManageBookingsActivity
            Intent intent = new Intent(AdminActivity.this, ManageBookingActivity.class);
            startActivity(intent);
        });

        btnManageEvents.setOnClickListener(v -> {
            // Navigate to ManageEventsActivity
            Intent intent = new Intent(AdminActivity.this, ManageEventsActivty.class);
            startActivity(intent);
        });

        btnManageUsers.setOnClickListener(v -> {
            // Navigate to ManageUsersActivity (if required)
            Intent intent = new Intent(AdminActivity.this, ManageUsersActivty.class);
            startActivity(intent);
        });
    }
}
