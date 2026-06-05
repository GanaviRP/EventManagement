/*package com.example.eventmanagement;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class View_Event extends AppCompatActivity {

    private BookingDatabaseHelper dbHelper;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_event);

        recyclerView = findViewById(R.id.recyclerView);
        dbHelper = new BookingDatabaseHelper(this);  // Initialize the database helper

        // Fetch all bookings from the database
        List<BookingData> bookingList = dbHelper.getAllBookings();

        // Set up the RecyclerView with an adapter
        BookingAdapter adapter = new BookingAdapter(bookingList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}*/
package com.example.eventmanagement;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class View_Event extends AppCompatActivity {
    private RecyclerView recyclerView;
    private BookingAdapter bookingAdapter;
    private BookingDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_event);

        dbHelper = new BookingDatabaseHelper(this);

        recyclerView = findViewById(R.id.recyclerView);  // Ensure correct ID
        recyclerView.setLayoutManager(new LinearLayoutManager(this));  // Set layout manager

        // Get all bookings from the database
        List<BookingData> bookingList = dbHelper.getAllBookings();

        bookingAdapter = new BookingAdapter(bookingList);  // Set up the adapter
        recyclerView.setAdapter(bookingAdapter);  // Attach the adapter
    }
}

