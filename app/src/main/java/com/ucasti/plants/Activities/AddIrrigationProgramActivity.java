package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;

import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityAddIrrigationProgrameBinding;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;

import java.util.Calendar;

public class AddIrrigationProgramActivity extends BaseActivity {

    ActivityAddIrrigationProgrameBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddIrrigationProgrameBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Context context = getApplicationContext();
        Resources resources = context.getResources();
        binding.tvNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), AddNextIrrigationProgramActivity.class));
            }
        });
        binding.etEndIrrigation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //جلب التاريخ الحالي و جعله الافتراضي
                Calendar now = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePickerDialog view, int year, int monthOfYear, int dayOfMonth) {
                                String date = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
                                binding.etEndIrrigation.setText(date);

                            }
                        },
                        now.get(Calendar.YEAR), // Initial year selection
                        now.get(Calendar.MONTH), // Initial month selection
                        now.get(Calendar.DAY_OF_MONTH) // Inital day selection
                );
                dpd.show(getSupportFragmentManager(), "DatePickerDialog");
            }
        });
        binding.etStartIrrigation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //جلب التاريخ الحالي و جعله الافتراضي
                Calendar now = Calendar.getInstance();
                DatePickerDialog dpd = DatePickerDialog.newInstance(
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePickerDialog view, int year, int monthOfYear, int dayOfMonth) {
                                String date = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
                                binding.etStartIrrigation.setText(date);
                            }
                        },
                        now.get(Calendar.YEAR), // Initial year selection
                        now.get(Calendar.MONTH), // Initial month selection
                        now.get(Calendar.DAY_OF_MONTH) // Inital day selection
                );
                dpd.show(getSupportFragmentManager(), "DatePickerDialog");
            }
        });
        binding.etEndIrrigationTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //جلب التاريخ الحالي و جعله الافتراضي
                Calendar now = Calendar.getInstance();
                TimePickerDialog timePickerDialog = TimePickerDialog.newInstance(
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePickerDialog view, int hourOfDay, int minute, int second) {
                                String amPm;

                                if (hourOfDay >= 12) {
//                                    amPm = R.string.;
                                    String text = resources.getString(R.string.Pm);
                                    amPm = text;
                                } else {
//                                    amPm = "صباحًا";
                                    String text = resources.getString(R.string.am);
                                    amPm = text;
                                }

                                String time = hourOfDay + ":" + minute + " " + amPm;
                                binding.etStartIrrigationTime.setText(time);

                            }
                        },
                        now.get(Calendar.HOUR_OF_DAY), // Initial year selection
                        now.get(Calendar.MINUTE),
                        false
                );
                timePickerDialog.show(getSupportFragmentManager(), "timePickerDialog");
            }
        });
        binding.etStartIrrigationTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //جلب التاريخ الحالي و جعله الافتراضي
                Calendar now = Calendar.getInstance();
                TimePickerDialog timePickerDialog = TimePickerDialog.newInstance(
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePickerDialog view, int hourOfDay, int minute, int second) {
                                String amPm;

                                if (hourOfDay >= 12) {
//                                    amPm = R.string.;
                                    String text = resources.getString(R.string.Pm);
                                    amPm = text;
                                } else {
//                                    amPm = "صباحًا";
                                    String text = resources.getString(R.string.am);
                                    amPm = text;
                                }

                                String time = hourOfDay + ":" + minute + " " + amPm;
                                binding.etStartIrrigationTime.setText(time);

                            }
                        },
                        now.get(Calendar.HOUR_OF_DAY), // Initial year selection
                        now.get(Calendar.MINUTE),
                        false
                );
                timePickerDialog.show(getSupportFragmentManager(), "timePickerDialog");
            }
        });

    }
}