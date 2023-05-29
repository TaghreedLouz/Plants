package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.LayoutInflater;

import com.ucasti.plants.R;
import com.ucasti.plants.databinding.ActivityMeasurementsBinding;

public class MeasurementsActivity extends AppCompatActivity {

    ActivityMeasurementsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMeasurementsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }
}