package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityAddIrrigationProgrameBinding;
import com.ucasti.plants.databinding.ActivityAddNextIrrigationProgrameBinding;

public class AddNextIrrigationProgramActivity extends BaseActivity {
    ActivityAddNextIrrigationProgrameBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddNextIrrigationProgrameBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

    }
}