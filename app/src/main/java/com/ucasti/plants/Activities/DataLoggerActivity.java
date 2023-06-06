package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.ucasti.plants.databinding.ActivityDataLoggerBinding;

public class DataLoggerActivity extends AppCompatActivity {

    ActivityDataLoggerBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDataLoggerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }
}