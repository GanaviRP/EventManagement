package com.example.eventmanagement;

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

public class Venu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_venu);
        ImageSlider imageSlider = findViewById(R.id.imageSlider);
        ArrayList<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(R.drawable.in1, ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.in2, ScaleTypes. FIT));
        slideModels.add(new SlideModel(R.drawable.in3, ScaleTypes. FIT));
        slideModels.add(new SlideModel(R.drawable.in4, ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.in5, ScaleTypes.FIT));
        imageSlider.setImageList(slideModels, ScaleTypes. FIT);

       // @SuppressLint({"MissingInflatedId", "LocalSuppress"})
        ImageSlider imageSlider1 = findViewById(R.id.imgslide);
        ArrayList<SlideModel> slideModel = new ArrayList<>();
        slideModel.add(new SlideModel(R.drawable.out1, ScaleTypes.FIT));
        slideModel.add(new SlideModel(R.drawable.out2, ScaleTypes. FIT));
        slideModel.add(new SlideModel(R.drawable.out3, ScaleTypes. FIT));
        slideModel.add(new SlideModel(R.drawable.out4, ScaleTypes.FIT));
        slideModel.add(new SlideModel(R.drawable.out5, ScaleTypes.FIT));
        imageSlider1.setImageList(slideModel, ScaleTypes. FIT);
        /*
        * ImageSlider imageSlider1 = findViewById(R.id.imgslide);
ArrayList<SlideModel> slideModel = new ArrayList<>();
slideModel.add(new SlideModel(R.drawable.out1, ScaleTypes.FIT));
// Add to the correct list
imageSlider1.setImageList(slideModel, ScaleTypes.FIT);

        * */
    }
}