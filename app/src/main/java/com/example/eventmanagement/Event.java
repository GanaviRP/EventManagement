package com.example.eventmanagement;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import java.util.List;

public class Event extends AppCompatActivity {
    RecyclerView recyclerView;
    List<DataClass> dataList;
    MyAdapter adapter;
    EventDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event);

        recyclerView = findViewById(R.id.recyclerView);
        if (recyclerView == null) {
            Log.e("Event", "RecyclerView is null");
            Toast.makeText(this, "Initialization error", Toast.LENGTH_SHORT).show();
            return;
        }

        recyclerView.setLayoutManager(new GridLayoutManager(this, 1));

        dbHelper = new EventDatabaseHelper(this);

        dataList = dbHelper.getAllEvents();

        if (dataList.isEmpty()) {
            dbHelper.insertEvent("Wedding", "A grand wedding event", "Java", R.drawable.wedding);
            dbHelper.insertEvent("Birthday", "A fun birthday party", "Kotlin", R.drawable.birthday);
            dbHelper.insertEvent("Reception", "A reception event", "Java", R.drawable.event);
            dbHelper.insertEvent("DjParty", "A DJ party", "Kotlin", R.drawable.dj);
            dbHelper.insertEvent("Conference", "A business conference", "Business", R.drawable.conference);
            dbHelper.insertEvent("Concert", "A live concert", "Music", R.drawable.concert);
            dataList = dbHelper.getAllEvents();
            Log.d("Event", "Inserted events and fetched again. Data size: " + dataList.size());
        }

        if (dataList == null || dataList.isEmpty()) {
            Toast.makeText(this, "No events found", Toast.LENGTH_SHORT).show();
            Log.d("Event", "No events found after insertion.");
        } else {
            adapter = new MyAdapter(this, dataList);
            recyclerView.setAdapter(adapter);
            Log.d("Event", "Events found: " + dataList.size());
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
