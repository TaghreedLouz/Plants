package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;

import com.ucasti.plants.R;
import com.ucasti.plants.databinding.ActivityCropsDetailsBinding;

public class CropsDetailsActivity extends AppCompatActivity {
    ActivityCropsDetailsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCropsDetailsBinding.inflate(getLayoutInflater());

        // Make ActionBar transparent
//        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
//        SpannableString s = new SpannableString(getString(R.string.tvCrops));
//        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        getSupportActionBar().setTitle(s);
//        getSupportActionBar().setElevation(0);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
//
//        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
//        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
//        getSupportActionBar().setHomeAsUpIndicator(backArrow);

        setContentView(binding.getRoot());

    }
}