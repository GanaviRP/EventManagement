package com.example.eventmanagement;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

// BookingDatabaseHelper.java
public class BookingDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "BookingDB";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_BOOKINGS = "Bookings";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_CUSTOMER_NAME = "customer_name";
    private static final String COLUMN_PHONE_NUMBER = "phone_number";
    private static final String COLUMN_EVENT_TYPE = "event_type";
    private static final String COLUMN_EVENT_DATE = "event_date";
    private static final String COLUMN_USER_ID = "user_id";
    public BookingDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_BOOKINGS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_CUSTOMER_NAME + " TEXT, " +
                COLUMN_PHONE_NUMBER + " TEXT, " +
                COLUMN_EVENT_TYPE + " TEXT, " +
                COLUMN_EVENT_DATE + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
        onCreate(db);
    }

    public long insertBooking(String customerName, String phoneNumber, String eventType, String eventDate) {
        try (SQLiteDatabase db = this.getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_CUSTOMER_NAME, customerName);
            values.put(COLUMN_PHONE_NUMBER, phoneNumber);
            values.put(COLUMN_EVENT_TYPE, eventType);
            values.put(COLUMN_EVENT_DATE, eventDate);

            long id = db.insert(TABLE_BOOKINGS, null, values);
            if (id == -1) {
                Log.e("BookingDatabaseHelper", "Failed to insert booking");
            }
            return id;
        } catch (Exception e) {
            Log.e("BookingDatabaseHelper", "Error inserting booking", e);
            return -1;
        }
    }

    public List<BookingData> getAllBookings() {
        List<BookingData> bookingList = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = this.getReadableDatabase();
            cursor = db.query(TABLE_BOOKINGS, null, null, null, null, null, null);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    int columnIndexId = cursor.getColumnIndex(COLUMN_ID);
                    int columnIndexCustomerName = cursor.getColumnIndex(COLUMN_CUSTOMER_NAME);
                    int columnIndexPhoneNumber = cursor.getColumnIndex(COLUMN_PHONE_NUMBER);
                    int columnIndexEventType = cursor.getColumnIndex(COLUMN_EVENT_TYPE);
                    int columnIndexEventDate = cursor.getColumnIndex(COLUMN_EVENT_DATE);

                    if (columnIndexId == -1 || columnIndexCustomerName == -1 ||
                            columnIndexPhoneNumber == -1 || columnIndexEventType == -1 ||
                            columnIndexEventDate == -1) {
                        Log.e("BookingDatabaseHelper", "Invalid column index");
                        continue; // Skip to the next record
                    }

                    int id = cursor.getInt(columnIndexId);
                    String customerName = cursor.getString(columnIndexCustomerName);
                    String phoneNumber = cursor.getString(columnIndexPhoneNumber);
                    String eventType = cursor.getString(columnIndexEventType);
                    String eventDate = cursor.getString(columnIndexEventDate);
                    int eventImageRes;  // You can determine the correct image resource based on eventType
                    switch (eventType) {
                        case "Wedding":
                            eventImageRes = R.drawable.wedding;
                            break;
                        case "Birthday":
                            eventImageRes = R.drawable.birthday;
                            break;
                        default:
                            eventImageRes = R.drawable.em;
                            break;
                    }

                    bookingList.add(new BookingData(id, customerName, phoneNumber, eventType, eventDate,eventImageRes));
                } while (cursor.moveToNext());
            } else {
                Log.e("BookingDatabaseHelper", "Cursor is null or has no records");
            }
        } catch (Exception e) {
            Log.e("BookingDatabaseHelper", "Error retrieving bookings", e);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null) {
                db.close();
            }
        }

        return bookingList;  // Return the list of bookings
    }

    // Method to get bookings for a specific user
    public List<BookingData> getBookingsForUser(int userId) {
        List<BookingData> bookingList = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = this.getReadableDatabase();
            cursor = db.query(TABLE_BOOKINGS, null, COLUMN_USER_ID + "=?", new String[]{String.valueOf(userId)}, null, null, null);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    // Retrieve booking data from cursor and create a BookingData object
                    @SuppressLint("Range") int bookingId = cursor.getInt(cursor.getColumnIndex(COLUMN_ID));
                    @SuppressLint("Range") String eventType = cursor.getString(cursor.getColumnIndex(COLUMN_EVENT_TYPE));
                    @SuppressLint("Range") String eventDate = cursor.getString(cursor.getColumnIndex(COLUMN_EVENT_DATE));

                    // Add the booking to the list
                    bookingList.add(new BookingData(bookingId, userId, eventType, eventDate));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e("BookingDatabaseHelper", "Error retrieving bookings for user", e);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null) {
                db.close();
            }
        }

        return bookingList;
    }

    public List<userdata> getAllUsers() {
        List<userdata> userList = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = this.getReadableDatabase();
            cursor = db.query("Users", null, null, null, null, null, null);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    // Retrieve user data from cursor and create a UserData object
                    @SuppressLint("Range") int userId = cursor.getInt(cursor.getColumnIndex(COLUMN_ID));
                    @SuppressLint("Range") String username = cursor.getString(cursor.getColumnIndex(COLUMN_CUSTOMER_NAME));
                    @SuppressLint("Range") String email = cursor.getString(cursor.getColumnIndex("email")); // Assuming "email" is a column in the Users table

                    // Add the user to the list
                    userList.add(new userdata(userId, username, email));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e("BookingDatabaseHelper", "Error retrieving users", e);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null) {
                db.close();
            }
        }

        return userList;
    }
    public boolean checkExistingBooking(String name, String eventType, String eventDate) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("bookings", null, "name=? AND event_type=? AND event_date=?", new String[]{name, eventType, eventDate}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

}
