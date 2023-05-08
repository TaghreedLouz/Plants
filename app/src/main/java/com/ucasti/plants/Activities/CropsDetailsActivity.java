package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.ucasti.plants.databinding.ActivityCropsDetailsBinding;

public class CropsDetailsActivity extends AppCompatActivity {
    ActivityCropsDetailsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCropsDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

    }
}