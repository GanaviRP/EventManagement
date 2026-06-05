package com.example.eventmanagement;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ManageUsersActivty extends AppCompatActivity {

    private BookingDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_users_activty);

        // Initialize the database helper
        dbHelper = new BookingDatabaseHelper(this);

        // Example user management logic




        // Display user bookings
        displayUserBookings();
    }

    private void displayUserBookings() {
        // Assuming you have a ListView in your layout with id "list_user_bookings"
        ListView listView = findViewById(R.id.list_user_bookings);

        // Get all users from the database
        List<userdata> users = dbHelper.getAllUsers();

        // Prepare data for the ListView
        List<HashMap<String, String>> userList = new ArrayList<>();
        for (userdata user : users) {
            // Get bookings for the current user
            List<BookingData> bookings = dbHelper.getBookingsForUser(user.getId());

            // If the user has bookings, add them to the list
            if (!bookings.isEmpty()) {
                // Create a HashMap to store user data
                HashMap<String, String> userData = new HashMap<>();
                userData.put("username", user.getUsername());
                userData.put("email", user.getEmail());

                // Prepare a string to display the user's bookings
                StringBuilder bookingInfo = new StringBuilder();
                for (BookingData booking : bookings) {
                    bookingInfo.append("Event: ").append(booking.getEventType()).append(", Date: ").append(booking.getEventDate()).append("\n");
                }
                userData.put("bookings", bookingInfo.toString());

                // Add user data to the list
                userList.add(userData);
            }
        }

        // Define the keys used in the HashMap
        String[] from = {"username", "email", "bookings"};

        // Define the corresponding layout elements to bind the data to
        int[] to = {R.id.text_username, R.id.text_email, R.id.text_bookings};

        // Create a SimpleAdapter for the ListView
        SimpleAdapter adapter = new SimpleAdapter(
                this,
                userList,
                R.layout.user_booking_list_item, // Layout for each list item
                from,
                to
        );

        // Set the adapter for the ListView
        listView.setAdapter(adapter);
    }

}
