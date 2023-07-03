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
import android.view.View;
import android.widget.Toast;

import com.ucasti.plants.R;
import com.ucasti.plants.databinding.ActivityDataLoggerBinding;

public class DataLoggerActivity extends AppCompatActivity implements USBSerialListener{

    ActivityDataLoggerBinding binding;
    USBSerialConnector mConnector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDataLoggerBinding.inflate(getLayoutInflater());


        // Make ActionBar transparent
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
        SpannableString s = new SpannableString(getString(R.string.tvLogger));
        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        getSupportActionBar().setTitle(s);
        getSupportActionBar().setElevation(0);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
        getSupportActionBar().setHomeAsUpIndicator(backArrow);
        setContentView(binding.getRoot());

        mConnector=USBSerialConnector.getInstance();
        binding.button.setEnabled(false);
        binding.editTextTextPersonName.setEnabled(false);
        binding.textView.setEnabled(false);
        binding.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String data = binding.editTextTextPersonName.getText().toString();
                mConnector.writeAsync(data.getBytes());
            }
        });

    }

    @Override
    public void onDataReceived(byte[] data) {
        if (data != null) {
            binding.textView.setText(binding.textView.getText()+"\n HEX>"+Utilities.bytesToString(data)+"\nSTRING>"+data);
        } else {

        }
    }

    @Override
    public void onErrorReceived(String data) {
        Toast.makeText(this, data, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onDeviceReady(ResponseStatus responseStatus) {
        binding.button.setEnabled(true);
        binding.editTextTextPersonName.setEnabled(true);
        binding.textView.setEnabled(true);
    }

    @Override
    public void onDeviceDisconnected() {
        Toast.makeText(this, "Device disconnected", Toast.LENGTH_LONG).show();
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        mConnector.setUsbSerialListener(this);
        mConnector.init(this, 115200);
    }
    @Override
    protected void onPause() {
        super.onPause();
        mConnector.pausedActivity();
    }
}