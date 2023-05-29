package com.ucasti.plants.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityHomeBinding;

public class HomeActivity extends BaseActivity {
ActivityHomeBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.layTimeAndDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(),TimeAndDateActivity.class));
            }
        });
        binding.layIrrigationTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(),IrrigationTimeActivity.class));
            }
        });

        binding.layMeasurements.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(),MeasurementsActivity.class));
            }
        });

    }
}