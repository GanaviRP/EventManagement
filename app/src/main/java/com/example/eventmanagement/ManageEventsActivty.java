package com.example.eventmanagement;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ManageEventsActivty extends AppCompatActivity {

    private EventDatabaseHelper dbHelper;  // Database helper
    private List<DataClass> eventList;  // List of events
    private RecyclerView recyclerView;  // RecyclerView to display events
    private MyAdapter adapter;  // Custom adapter

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_events_activty);

        // Initialize UI components
        EditText etEventName = findViewById(R.id.et_event_name);
        EditText etEventDesc = findViewById(R.id.et_event_desc);
        Button btnCreateEvent = findViewById(R.id.btn_create_event);
        recyclerView = findViewById(R.id.recyclerView);

        // Initialize database and list
        dbHelper = new EventDatabaseHelper(this);  // Initialize the database helper
        eventList = new ArrayList<>();
        adapter = new MyAdapter(this, eventList);

        // Set up RecyclerView with a LinearLayoutManager
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Load events from database
        loadEvents();

        // Handle "Create Event" button click
        btnCreateEvent.setOnClickListener(v -> {
            String eventName = etEventName.getText().toString().trim();
            String eventDesc = etEventDesc.getText().toString().trim();

            if (eventName.isEmpty() || eventDesc.isEmpty()) {
                Toast.makeText(this, "Please fill out all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Insert new event into the database
                dbHelper.insertEvent(eventName, eventDesc, "Category", R.drawable.em);
                Toast.makeText(this, "Event created successfully!", Toast.LENGTH_SHORT).show();

                // Refresh the event list and RecyclerView
                loadEvents();  // Reload events to reflect the newly created event
            }
        });
    }

    // Method to load all events from the database
    private void loadEvents() {
        eventList.clear();  // Clear the existing list
        eventList.addAll(dbHelper.getAllEvents());  // Get all events from the database
        adapter.notifyDataSetChanged();  // Notify adapter of data change
    }
}
