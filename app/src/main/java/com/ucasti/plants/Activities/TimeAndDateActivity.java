package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;

import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityTimeAndDateBinding;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;

import java.util.Calendar;

public class TimeAndDateActivity extends BaseActivity {
    ActivityTimeAndDateBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTimeAndDateBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.tvDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //جلب التاريخ الحالي و جعله الافتراضي
                Calendar now = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePickerDialog view, int year, int monthOfYear, int dayOfMonth) {
                                binding.tvDate.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year);
                            }
                        },
                        now.get(Calendar.YEAR), // Initial year selection
                        now.get(Calendar.MONTH), // Initial month selection
                        now.get(Calendar.DAY_OF_MONTH) // Inital day selection
                );
                dpd.show(getSupportFragmentManager(), "DatePickerDialog");
            }
        });
        binding.tvTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //جلب التاريخ الحالي و جعله الافتراضي
                Calendar now = Calendar.getInstance();
                TimePickerDialog timePickerDialog = TimePickerDialog.newInstance(
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePickerDialog view, int hourOfDay, int minute, int second) {
                                binding.tvTime.setText(hourOfDay + ":" + minute);
                            }
                        },
                        now.get(Calendar.HOUR_OF_DAY), // Initial year selection
                        now.get(Calendar.MINUTE),
                        true
                );
                timePickerDialog.show(getSupportFragmentManager(), "timePickerDialog");
            }
        });
        binding.swAuto.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (!isChecked){
                    binding.layoutTime.setVisibility(View.GONE);
                    binding.line2.setVisibility(View.GONE);
                    binding.layoutZone.setEnabled(false);
                }else{
                    binding.layoutTime.setVisibility(View.VISIBLE);
                    binding.line2.setVisibility(View.VISIBLE);
                    binding.layoutZone.setEnabled(true);
                }
            }
        });
    }
}