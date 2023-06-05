package com.ucasti.plants.Activities;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.ucasti.plants.Adapters.FragmentVPAdapter;
import com.ucasti.plants.Database.Program;
import com.ucasti.plants.Fragments.AddIrrigationProgramFragment;
import com.ucasti.plants.Fragments.AddNextIrrigationProgramFragment;
import com.ucasti.plants.Listeneres.IrrigationListener;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityAddIrrigationProgrameBinding;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class AddIrrigationProgramActivity extends BaseActivity implements IrrigationListener {

    ActivityAddIrrigationProgrameBinding binding;
    List<Fragment> fragments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddIrrigationProgrameBinding.inflate(getLayoutInflater());

        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
        SpannableString s = new SpannableString(getString(R.string.add_irrigation_program));
        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        getSupportActionBar().setTitle(s);
        getSupportActionBar().setElevation(0);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
        getSupportActionBar().setHomeAsUpIndicator(backArrow);

        setContentView(binding.getRoot());

        fragments = new ArrayList<>();
        fragments.add(new AddIrrigationProgramFragment());

        FragmentVPAdapter adapter = new FragmentVPAdapter(this, fragments);
        binding.viewPager2.setAdapter(adapter);
        binding.viewPager2.setUserInputEnabled(false);


//        Context context = getApplicationContext();
//        Resources resources = context.getResources();
//
//        intent = getIntent();
//        if (intent.getStringExtra("source").equals("edit")) {
//            Program program = (Program) intent.getSerializableExtra("program");
//            binding.etProgramName.setText(program.getName());
//            binding.etStartIrrigation.setText(program.getStartIrrigation());
//            binding.etStartIrrigationTime.setText(program.getEndIrrigationTime());
//            binding.etEndIrrigation.setText(program.getEndIrrigation());
//            binding.etEndIrrigationTime.setText(program.getEndIrrigationTime());
//            binding.etNumOfDay.setText(program.getNumberOfDay());
//        }
//        binding.tvNext.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                String programName = binding.etProgramName.getText().toString().trim();
//                String startIrrigation = binding.etStartIrrigation.getText().toString().trim();
//                String startIrrigationTime = binding.etStartIrrigationTime.getText().toString().trim();
//                String endIrrigation = binding.etEndIrrigation.getText().toString().trim();
//                String endIrrigationTime = binding.etEndIrrigationTime.getText().toString().trim();
//                String numOfDay = binding.etNumOfDay.getText().toString().trim();
//                String irrigationCycle = binding.spIrrigationCycle.getSelectedItem().toString();
//
//                if (programName.isEmpty()) {
//                    binding.etProgramName.setError("قم بملء هذا الحق");
//                } else if (startIrrigation.isEmpty()) {
//                    binding.etStartIrrigation.setError("قم بملء هذا الحق");
//                } else if (startIrrigationTime.isEmpty()) {
//                    binding.etProgramName.setError("قم بملء هذا الحق");
//                } else if (endIrrigation.isEmpty()) {
//                    binding.etEndIrrigation.setError("قم بملء هذا الحق");
//                } else if (endIrrigationTime.isEmpty()) {
//                    binding.etEndIrrigationTime.setError("قم بملء هذا الحق");
//                } else if (numOfDay.isEmpty()) {
//                    binding.etNumOfDay.setError("قم بملء هذا الحق");
//                } else {
//                    if (intent.getStringExtra("source").equals("add")) {
//                        Program program = new Program(programName,
//                                startIrrigation, startIrrigationTime,
//                                endIrrigation, endIrrigationTime,
//                                numOfDay, irrigationCycle,
//                                "", "", "", "");
//                        Intent intent1 = new Intent(getBaseContext(), AddNextIrrigationProgramActivity.class);
//                        long programID = model.insertProgram(program);
//                        intent1.putExtra("programID", programID);
//                        intent1.putExtra("programName", programName);
//                        intent1.putExtra("startIrrigation", startIrrigation);
//                        intent1.putExtra("startIrrigationTime", startIrrigationTime);
//                        intent1.putExtra("endIrrigation", endIrrigation);
//                        intent1.putExtra("endIrrigationTime", endIrrigationTime);
//                        intent1.putExtra("numOfDay", numOfDay);
//                        intent1.putExtra("irrigationCycle", irrigationCycle);
//                        intent1.putExtra("sourceNext","addNext");
//                        startActivity(intent1);
//                    } else if (intent.getStringExtra("source").equals("edit")) {
//                        Intent intent1 = new Intent(getBaseContext(), AddNextIrrigationProgramActivity.class);
//                        Program program = (Program) intent.getSerializableExtra("program");
//                        intent1.putExtra("programID",program.getProgramId());
//                        intent1.putExtra("programName", programName);
//                        intent1.putExtra("startIrrigation", startIrrigation);
//                        intent1.putExtra("startIrrigationTime", startIrrigationTime);
//                        intent1.putExtra("endIrrigation", endIrrigation);
//                        intent1.putExtra("endIrrigationTime", endIrrigationTime);
//                        intent1.putExtra("numOfDay", numOfDay);
//                        intent1.putExtra("irrigationCycle", irrigationCycle);
//                        intent1.putExtra("sourceNext","editNext");
//                        intent1.putExtra("program",program);
//                        intent1.putExtra("programId",intent.getLongExtra("programId",-1));
//                        startActivity(intent1);
//                    }
//
//                }
//
//            }
//        });
//
//        binding.etEndIrrigation.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                //جلب التاريخ الحالي و جعله الافتراضي
//                Calendar now = Calendar.getInstance();
//                DatePickerDialog dpd = DatePickerDialog.newInstance(
//                        new DatePickerDialog.OnDateSetListener() {
//                            @Override
//                            public void onDateSet(DatePickerDialog view, int year, int monthOfYear, int dayOfMonth) {
//                                String date = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
//                                binding.etEndIrrigation.setText(date);
//
//                            }
//                        },
//                        now.get(Calendar.YEAR), // Initial year selection
//                        now.get(Calendar.MONTH), // Initial month selection
//                        now.get(Calendar.DAY_OF_MONTH) // Inital day selection
//                );
//                dpd.show(getSupportFragmentManager(), "DatePickerDialog");
//            }
//        });
//        binding.etStartIrrigation.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                //جلب التاريخ الحالي و جعله الافتراضي
//                Calendar now = Calendar.getInstance();
//                DatePickerDialog dpd = DatePickerDialog.newInstance(
//                        new DatePickerDialog.OnDateSetListener() {
//                            @Override
//                            public void onDateSet(DatePickerDialog view, int year, int monthOfYear, int dayOfMonth) {
//                                String date = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
//                                binding.etStartIrrigation.setText(date);
//                            }
//                        },
//                        now.get(Calendar.YEAR), // Initial year selection
//                        now.get(Calendar.MONTH), // Initial month selection
//                        now.get(Calendar.DAY_OF_MONTH) // Inital day selection
//                );
//                dpd.show(getSupportFragmentManager(), "DatePickerDialog");
//            }
//        });
//        binding.etEndIrrigationTime.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                //جلب التاريخ الحالي و جعله الافتراضي
//                Calendar now = Calendar.getInstance();
//                TimePickerDialog timePickerDialog = TimePickerDialog.newInstance(
//                        new TimePickerDialog.OnTimeSetListener() {
//                            @Override
//                            public void onTimeSet(TimePickerDialog view, int hourOfDay, int minute, int second) {
//                                String amPm;
//
//                                if (hourOfDay >= 12) {
////                                    amPm = R.string.;
//                                    String text = resources.getString(R.string.Pm);
//                                    amPm = text;
//                                } else {
////                                    amPm = "صباحًا";
//                                    String text = resources.getString(R.string.am);
//                                    amPm = text;
//                                }
//
//                                String time = hourOfDay + ":" + minute + " " + amPm;
//                                binding.etEndIrrigationTime.setText(time);
//
//                            }
//                        },
//                        now.get(Calendar.HOUR_OF_DAY), // Initial year selection
//                        now.get(Calendar.MINUTE),
//                        false
//                );
//                timePickerDialog.show(getSupportFragmentManager(), "timePickerDialog");
//            }
//        });
//        binding.etStartIrrigationTime.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                //جلب التاريخ الحالي و جعله الافتراضي
//                Calendar now = Calendar.getInstance();
//                TimePickerDialog timePickerDialog = TimePickerDialog.newInstance(
//                        new TimePickerDialog.OnTimeSetListener() {
//                            @Override
//                            public void onTimeSet(TimePickerDialog view, int hourOfDay, int minute, int second) {
//                                String amPm;
//
//                                if (hourOfDay >= 12) {
////                                    amPm = R.string.;
//                                    String text = resources.getString(R.string.Pm);
//                                    amPm = text;
//                                } else {
////                                    amPm = "صباحًا";
//                                    String text = resources.getString(R.string.am);
//                                    amPm = text;
//                                }
//
//                                String time = hourOfDay + ":" + minute + " " + amPm;
//                                binding.etStartIrrigationTime.setText(time);
//
//                            }
//                        },
//                        now.get(Calendar.HOUR_OF_DAY), // Initial year selection
//                        now.get(Calendar.MINUTE),
//                        false
//                );
//                timePickerDialog.show(getSupportFragmentManager(), "timePickerDialog");
//            }
//        });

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