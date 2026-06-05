package com.example.eventmanagement;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AdapterView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class Booking extends AppCompatActivity {

    private BookingDatabaseHelper dbHelper;  // Database helper
    private Calendar selectedDate;  // For date selection

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);  // Use your layout file name
        EditText tamount=findViewById(R.id.et_total_amount);
        // Initialize UI components
        EditText etName = findViewById(R.id.et_name);
        EditText etPhone = findViewById(R.id.et_phone);
        Spinner spinnerEventType = findViewById(R.id.spinner_event_type);
        Spinner spinnerVenueType = findViewById(R.id.spinner_venue_type);
        Spinner spinnerVenue = findViewById(R.id.spinner_venue);
        Spinner spinnerFoodItems = findViewById(R.id.spinner_food_items);
        Button btnBookNow = findViewById(R.id.btn_book_now);
        Button btnPickDate = findViewById(R.id.btn_pick_date);

        dbHelper = new BookingDatabaseHelper(this);  // Initialize the database helper
        setSpinnerValues(spinnerEventType, new String[]{"Wedding", "Birthday", "Reception","DjParty","Conference","Concert"});
        setSpinnerValues(spinnerVenueType, new String[]{"Indoor", "Outdoor"});
        setSpinnerValues(spinnerVenue, new String[]{"Banquet Hall", "Garden", "Beach"});
        setSpinnerValues(spinnerFoodItems, new String[]{"Vegetarian", "Non-Vegetarian", "Mixed"});

        // Set Spinner values with sample data


        // Handle the event type spinner selection
        spinnerEventType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedEventType = (String) parent.getItemAtPosition(position);
                // Update the total amount based on the selected event type
                updateTotalAmount(selectedEventType);
            }



            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });

        // Handle the "Book Now" button click
        btnBookNow.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String eventType = spinnerEventType.getSelectedItem().toString();  // Get the event type
            //String totalAmount = et_total_amount.getText().toString().trim();  // Get the total amount

            if (name.isEmpty() || phone.isEmpty() || selectedDate == null) {
                Toast.makeText(this, "Please fill out all required fields.", Toast.LENGTH_SHORT).show();
            } else {
                SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                String eventDate = dateFormat.format(selectedDate.getTime());
               /* boolean exists = dbHelper.checkExistingBooking(name, eventType, eventDate);
                if (exists) {
                    Toast.makeText(this, "You have already booked this event.", Toast.LENGTH_SHORT).show();
                    return;
                }*/
                long bookingId = dbHelper.insertBooking(name, phone, eventType, eventDate);

                if (bookingId != -1) {  // If booking is successful
                    // Display a toast indicating success
                    Toast.makeText(this, "Booking successful for " + name + "!", Toast.LENGTH_SHORT).show();
                    Intent in = new Intent(Booking.this, Payment.class);
                    startActivity(in);
                } else {  // If booking fails
                    Toast.makeText(this, "Booking failed.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Handle the "Pick a Date" button click
        btnPickDate.setOnClickListener(v -> showDatePicker());
    }

    // Method to update the total amount based on the selected event type
    private void updateTotalAmount(String eventType) {
        EditText etTotalAmount = findViewById(R.id.et_total_amount);
        // Update the total amount based on the event type
        if (eventType.equals("Wedding")) {
            etTotalAmount.setText("90000");
        } else if (eventType.equals("Birthday")) {
            etTotalAmount.setText("50000");
        } else if (eventType.equals("Reception")) {
            etTotalAmount.setText("75000");
        }else if (eventType.equals("DjParty")) {
            etTotalAmount.setText("85000");
        }else if (eventType.equals("Conference")) {
            etTotalAmount.setText("75000");
        }else if (eventType.equals("Concert")) {
            etTotalAmount.setText("7500000");
        }
    }

    // Populate the Spinners with values
    private void setSpinnerValues(Spinner spinner, String[] values) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                values
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();  // Current date
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    selectedDate = Calendar.getInstance();
                    selectedDate.set(selectedYear, selectedMonth, selectedDay);

                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    String dateString = dateFormat.format(selectedDate.getTime());
                    Toast.makeText(this, "Selected date: " + dateString, Toast.LENGTH_SHORT).show();
                },
                year,
                month,
                day
        );

        datePickerDialog.show();  // Show the date picker
    }
}