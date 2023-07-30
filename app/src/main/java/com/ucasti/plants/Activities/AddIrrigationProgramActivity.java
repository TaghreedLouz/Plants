package com.ucasti.plants.Activities;


import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;


import androidx.fragment.app.Fragment;

import com.ucasti.plants.Adapters.FragmentVPAdapter;
import com.ucasti.plants.Database.Program;
import com.ucasti.plants.Fragments.AddIrrigationProgramFragment;
import com.ucasti.plants.Fragments.AddNextIrrigationProgramFragment;
import com.ucasti.plants.Listeneres.IrrigationListener;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityAddIrrigationProgramBinding;


import java.util.ArrayList;
import java.util.List;

public class AddIrrigationProgramActivity extends BaseActivity implements IrrigationListener {

    ActivityAddIrrigationProgramBinding binding;
    List<Fragment> fragments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddIrrigationProgramBinding.inflate(getLayoutInflater());

//        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
//        SpannableString s = new SpannableString(getString(R.string.add_irrigation_program));
//        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        getSupportActionBar().setTitle(s);
//        getSupportActionBar().setElevation(0);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
//        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
//        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
//        getSupportActionBar().setHomeAsUpIndicator(backArrow);

        setContentView(binding.getRoot());

        fragments = new ArrayList<>();
        fragments.add(new AddIrrigationProgramFragment());

        FragmentVPAdapter adapter = new FragmentVPAdapter(this, fragments);
        binding.viewPager2.setAdapter(adapter);
        binding.viewPager2.setUserInputEnabled(false);


    }

    @Override
    public void onSendDate(long programID, String programName, String startIrrigation,
                           String startIrrigationTime, String endIrrigation, String endIrrigationTime,
                           String numOfDay, String irrigationCycle, String sourceNext, Program program) {
        Log.d("sourceNext", sourceNext);

        Fragment fragment = AddNextIrrigationProgramFragment.newInstance(programID, programName, startIrrigation, startIrrigationTime,
                endIrrigation, endIrrigationTime, numOfDay, irrigationCycle, sourceNext, program);
        fragments.add(fragment);

        binding.viewPager2.setCurrentItem(binding.viewPager2.getCurrentItem() + 1, false);

    }

    @Override
    public void onPreviousClick(Program program, String sourcePrevious) {
        binding.viewPager2.setCurrentItem(binding.viewPager2.getCurrentItem() - 1, false);
        if (sourcePrevious != null) {
            if (sourcePrevious.equals("addPrevious")) {
                model.deleteProgram(program);
            }
        }
    }
}