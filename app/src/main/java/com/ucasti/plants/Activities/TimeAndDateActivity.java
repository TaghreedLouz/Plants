package com.ucasti.plants.Activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;

import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.databinding.ActivityTimeAndDateBinding;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class TimeAndDateActivity extends BaseActivity {
    ActivityTimeAndDateBinding binding;
    SharedPreferences sp;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTimeAndDateBinding.inflate(getLayoutInflater());


        // Make ActionBar transparent
//        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
//        SpannableString s = new SpannableString(getString(R.string.tvTimeAndDate));
//        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        getSupportActionBar().setTitle(s);
//        getSupportActionBar().setElevation(0);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
//
//        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
//        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
//        getSupportActionBar().setHomeAsUpIndicator(backArrow);


        setContentView(binding.getRoot());

        sp = getSharedPreferences("settingShared", MODE_PRIVATE);
        editor = sp.edit();
        Context context = getApplicationContext();
        Resources resources = context.getResources();

        // Get the current device date and time
        String currentDate = getCurrentDate();
        String currentTime = getCurrentTime();

        // Update the date and time in the respective TextViews
        binding.tvDate.setText(currentDate);
        binding.tvTime.setText(currentTime);


        binding.imgEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Settings.ACTION_DATE_SETTINGS));
            }
        });

        binding.tvDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Settings.ACTION_DATE_SETTINGS));
            }
        });

        binding.tvTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Settings.ACTION_DATE_SETTINGS));
            }
        });

//
//        if (sp.getBoolean("Automatically", false)) {
//            binding.swAuto.setChecked(true);
//            binding.tvTime.setEnabled(false);
//            binding.tvDate.setEnabled(false);
//            binding.tvTime.setTextColor(Color.parseColor("#959595"));
//            binding.tvDate.setTextColor(Color.parseColor("#959595"));
//        } else {
//            binding.tvDate.setTextColor(Color.BLACK);
//            binding.tvTime.setTextColor(Color.BLACK);
//            binding.swAuto.setChecked(false);
//            binding.tvTime.setEnabled(true);
//            binding.tvDate.setEnabled(true);
//        }
//
//        if (sp.getBoolean("24Hour", false)) {
//            binding.sw24Hour.setChecked(true);
//        } else {
//            binding.sw24Hour.setChecked(false);
//        }
//        String time = sp.getString("time", null);
//        String date = sp.getString("date", null);
//        if (time != null) {
//            binding.tvTime.setText(time);
//        }
//        if (date != null) {
//            binding.tvDate.setText(date);
//        }
//        binding.tvDate.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                //جلب التاريخ الحالي و جعله الافتراضي
//                Calendar now = Calendar.getInstance();
//                DatePickerDialog dpd = DatePickerDialog.newInstance(
//                        new DatePickerDialog.OnDateSetListener() {
//                            @Override
//                            public void onDateSet(DatePickerDialog view, int year, int monthOfYear, int dayOfMonth) {
//                                String date = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
//                                binding.tvDate.setText(date);
//                                editor.putString("date", date);
//                                editor.apply();
//                            }
//                        },
//                        now.get(Calendar.YEAR), // Initial year selection
//                        now.get(Calendar.MONTH), // Initial month selection
//                        now.get(Calendar.DAY_OF_MONTH) // Inital day selection
//                );
//                dpd.show(getSupportFragmentManager(), "DatePickerDialog");
//            }
//        });
//        binding.tvTime.setOnClickListener(new View.OnClickListener() {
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
//                                // Convert the hour of day to 12-hour format
////                                int hour = hourOfDay % 12;
////                                if (hour == 0) {
////                                    hour = 12;
////                                }
//
////                                Calendar calendar = Calendar.getInstance();
////                                calendar.set(Calendar.HOUR_OF_DAY,hourOfDay);
////                                calendar.set(Calendar.MINUTE,minute);
////                                calendar.set(Calendar.SECOND,second);
////
////                                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm",Locale.ENGLISH);
////                                String datein24=simpleDateFormat.format(calendar.getTime());
////                                Log.d("simpleDateFormat",datein24);
//
////                                String time = String.format(Locale.getDefault(), "%02d:%02d %s", hour, minute, amPm);
//                                String time = hourOfDay + ":" + minute+" " +amPm ;
//                                binding.tvTime.setText(time);
//                                editor.putString("time", time);
//                                editor.apply();
//                            }
//                        },
//                        now.get(Calendar.HOUR_OF_DAY), // Initial year selection
//                        now.get(Calendar.MINUTE),
//                        false
//                );
//                timePickerDialog.show(getSupportFragmentManager(), "timePickerDialog");
//            }
//        });
//        binding.swAuto.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
//                if (!isChecked) {
//                    binding.layoutZone.setEnabled(false);
//                    binding.tvTime.setEnabled(true);
//                    binding.tvDate.setEnabled(true);
//                    binding.tvDate.setTextColor(Color.BLACK);
//                    binding.tvTime.setTextColor(Color.BLACK);
//                    editor.putBoolean("Automatically", false);
//                    editor.apply();
//                } else {
//                    binding.layoutZone.setEnabled(true);
//                    binding.tvTime.setEnabled(false);
//                    binding.tvDate.setEnabled(false);
//                    binding.tvDate.setTextColor(Color.parseColor("#959595"));
//                    binding.tvTime.setTextColor(Color.parseColor("#959595"));
//                    editor.putBoolean("Automatically", true);
//                    editor.apply();
//                }
//            }
//        });
//        binding.sw24Hour.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
//                if (isChecked) {
//                    editor.putBoolean("24Hour", true);
//                    editor.apply();
//                    SimpleDateFormat twelveHourFormat = new SimpleDateFormat("hh:mm");
//                    SimpleDateFormat twentyFourHourFormat = new SimpleDateFormat("HH:mm");
////                    String twelveHourTime = sp.getString("time", null); // وقت محدد بتنسيق 12 ساعة
//
////                    Date date = null; // تحليل الوقت المحدد
////                    try {
////                        date = twelveHourFormat.parse(twelveHourTime);
////                    } catch (ParseException e) {
////                        throw new RuntimeException(e);
////                    }
////                    String twentyFourHourTime = twentyFourHourFormat.format(date); // تحويل الوقت إلى التنسيق الزمني للـ 24 ساعة
////                    binding.tvTime.setText(twentyFourHourTime);
//
////                    String time = sp.getString("time", null);
//////                    SimpleDateFormat format = new SimpleDateFormat("HH:mm");
////                    SimpleDateFormat twentyFourHourFormat = new SimpleDateFormat("HH:mm");
////
////                    Date d;
////
////                    try {
////                        d = twentyFourHourFormat.parse(time);
////                    } catch (ParseException e) {
////                        throw new RuntimeException(e);
////                    }
////                    String  f = twentyFourHourFormat.format(d);
////                    String arwa;
////                    if (f.equals(time)){
////                        arwa = f +"AM";
////                    }else {
////                        arwa = f +"pm";
////                    }
////                    binding.tvTime.setText(arwa);
//                } else {
//                    editor.putBoolean("24Hour", false);
//                    editor.apply();
//                }
//            }
//        });
    }
    private String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(new Date());
    }

    private String getCurrentTime() {
        SimpleDateFormat sdf;
        if (android.text.format.DateFormat.is24HourFormat(getApplicationContext())) {
            sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());
        } else {
            sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        }
        return sdf.format(new Date());
    }


    @Override
    protected void onResume() {
        super.onResume();

        // Get the current device date and time
        String currentDate = getCurrentDate();
        String currentTime = getCurrentTime();

        // Update the date and time in the respective TextViews
        binding.tvDate.setText(currentDate);
        binding.tvTime.setText(currentTime);
    }
}