package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityHomeBinding;

public class HomeActivity extends BaseActivity {
ActivityHomeBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

    }
}