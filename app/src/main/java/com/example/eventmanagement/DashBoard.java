package com.example.eventmanagement;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class DashBoard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dash_board);
    }

    public void event(View view) {
        Intent in =new Intent(DashBoard.this, Event.class);
        startActivity(in);
    }

    public void bookevent(View view) {
        Intent in =new Intent(DashBoard.this, Themes.class);
        startActivity(in);
    }

    public void venu(View view) {
        Intent in =new Intent(DashBoard.this,Venu.class);
        startActivity(in);
    }

    public void Menu(View view) {
        Intent in = new Intent(DashBoard.this,Menu.class);
        startActivity(in);
    }

    public void themes(View view) {
        Intent intent = new Intent(DashBoard.this,View_Event.class);
        intent.putExtra("EVENT_TITLE", "Birthday");  // Example data
        intent.putExtra("EVENT_DESC", "A fun birthday party");
        intent.putExtra("EVENT_IMAGE_RES", R.drawable.birthday);  // Pass image resource
        intent.putExtra("CUSTOMER_NAME", "John Doe");
        intent.putExtra("EVENT_DATE", "15/10/2024");
        startActivity(intent);

    }


}