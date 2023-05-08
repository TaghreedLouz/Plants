package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityAddIrrigationProgrameBinding;

public class AddIrrigationProgramActivity extends BaseActivity {

    ActivityAddIrrigationProgrameBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddIrrigationProgrameBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.tvNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(),AddNextIrrigationProgramActivity.class));
            }
        });


    }
}