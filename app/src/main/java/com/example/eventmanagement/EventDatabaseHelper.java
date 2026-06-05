package com.example.eventmanagement;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;
import android.content.ContentValues;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class EventDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "events.db";
    private static final int DATABASE_VERSION = 1;

    public EventDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE events (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, description TEXT, category TEXT, image INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS events");
        onCreate(db);
    }

    public void insertEvent(String name, String description, String category, int image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("description", description);
        values.put("category", category);
        values.put("image", image);
        long result = db.insert("events", null, values);
        if (result == -1) {
            Log.e("EventDatabaseHelper", "Failed to insert event: " + name);
        } else {
            Log.d("EventDatabaseHelper", "Successfully inserted event: " + name);
        }
        db.close();
    }

    public List<DataClass> getAllEvents() {
        List<DataClass> events = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM events", null);
        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                int image = cursor.getInt(cursor.getColumnIndexOrThrow("image"));
                events.add(new DataClass(name, description, category, image));
            } while (cursor.moveToNext());
        } else {
            Log.d("EventDatabaseHelper", "No events found in the database.");
        }
        cursor.close();
        db.close();

        Log.d("EventDatabaseHelper", "Retrieved " + events.size() + " events from the database.");
        for (DataClass event : events) {
            Log.d("EventDatabaseHelper", "Event: " + event.getDataTitle() + ", " + event.getDataDesc());
        }

        return events;
    }
}
