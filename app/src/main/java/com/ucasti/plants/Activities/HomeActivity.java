package com.ucasti.plants.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;

import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityHomeBinding;

import java.text.SimpleDateFormat;
import java.util.Date;

public class HomeActivity extends BaseActivity {
    ActivityHomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        getSupportActionBar().hide();

        binding.layTimeAndDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(Settings.ACTION_DATE_SETTINGS));

                //  startActivity(new Intent(getBaseContext(),TimeAndDateActivity.class));
            }
        });
        binding.layCropsDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //   startActivity(new Intent(getBaseContext(), CropsDetailsActivity.class));
            }
        });
        binding.layIrrigationProgram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), IrrigationTimeActivity.class));
            }
        });
        binding.layInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(),InfoActivity.class));
            }
        });
        binding.layMeasurements.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), MeasurementsActivity.class));
            }
        });
        binding.laySetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), SettingActivity.class));
            }
        });
        binding.layDataLogger.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), DataLoggerActivity.class));
            }
        });
        binding.layScada.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), ScadaActivity.class));
            }
        });

    }
}