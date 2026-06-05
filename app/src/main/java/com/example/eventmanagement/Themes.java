package com.example.eventmanagement;

import static com.example.eventmanagement.R.id.imageSlider;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;

import java.util.ArrayList;

public class Themes extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_themes);
        
        ImageSlider imageSlider = findViewById(R.id.image);
        ArrayList<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(R.drawable.in1, ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.in2, ScaleTypes. FIT));
        slideModels.add(new SlideModel(R.drawable.in3, ScaleTypes. FIT));
        slideModels.add(new SlideModel(R.drawable.in4, ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.in5, ScaleTypes.FIT));
        imageSlider.setImageList(slideModels, ScaleTypes. FIT);
    }
}