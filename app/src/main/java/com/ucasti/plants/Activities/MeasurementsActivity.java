package com.ucasti.plants.Activities;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.Window;
import android.view.WindowManager;

import com.ucasti.plants.Adapters.FertilizerValuesAdapter;
import com.ucasti.plants.Adapters.FlowRateFertilizerAdapter;
import com.ucasti.plants.Adapters.FlowRateQuantityAdapter;
import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityMeasurementsBinding;

import java.util.ArrayList;

public class MeasurementsActivity extends BaseActivity {

    FlowRateQuantityAdapter flowRateQuantityAdapter;
    FertilizerValuesAdapter fertilizerValuesAdapter;
    FlowRateFertilizerAdapter flowRateFertilizerAdapter;
    ActivityMeasurementsBinding binding;

    ArrayList<Fertilizer> fertilizerValuesList;
    ArrayList<Fertilizer> flowRateQuantityList;
    ArrayList<Fertilizer> flowRateFertilizerList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMeasurementsBinding.inflate(getLayoutInflater());
        // Make ActionBar transparent
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
        SpannableString s = new SpannableString(getString(R.string.Measurements));
        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        getSupportActionBar().setTitle(s);
        getSupportActionBar().setElevation(0);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
        getSupportActionBar().setHomeAsUpIndicator(backArrow);






        setContentView(binding.getRoot());


        fertilizerValuesList = new ArrayList<>();
        flowRateQuantityList = new ArrayList<>();
        flowRateFertilizerList = new ArrayList<>();

        fertilizerValuesList.add(new Fertilizer("oxygen","22 TC",1));
        fertilizerValuesList.add(new Fertilizer("TC","33 TC",1));

        flowRateQuantityList.add(new Fertilizer("oxygen222","22 TC",1));
        flowRateQuantityList.add(new Fertilizer("TC222","33 TC",1));

        flowRateFertilizerList.add(new Fertilizer("oxygen333","22 TC",1));
        flowRateFertilizerList.add(new Fertilizer("TC33","33 TC",1));


        fertilizerValuesAdapter = new FertilizerValuesAdapter(fertilizerValuesList);
        binding.rvFertilizerValues.setAdapter(fertilizerValuesAdapter);
        binding.rvFertilizerValues.setLayoutManager(new LinearLayoutManager(MeasurementsActivity.this, RecyclerView.VERTICAL, false));

        flowRateQuantityAdapter = new FlowRateQuantityAdapter(flowRateQuantityList);
        binding.rvFlowRateQuantity.setAdapter(flowRateQuantityAdapter);
        binding.rvFlowRateQuantity.setLayoutManager(new LinearLayoutManager(MeasurementsActivity.this, RecyclerView.VERTICAL, false));

        flowRateFertilizerAdapter = new FlowRateFertilizerAdapter(flowRateFertilizerList);
        binding.rvFlowRateFertilizer.setAdapter(flowRateFertilizerAdapter);
        binding.rvFlowRateFertilizer.setLayoutManager(new LinearLayoutManager(MeasurementsActivity.this, RecyclerView.VERTICAL, false));




    }
}