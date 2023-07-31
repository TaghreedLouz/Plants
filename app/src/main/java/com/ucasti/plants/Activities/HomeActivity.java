package com.ucasti.plants.Activities;

import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Toast;

import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.Utilities.Plants;
import com.ucasti.plants.databinding.ActivityHomeBinding;


public class HomeActivity extends BaseActivity {
    ActivityHomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
//        getSupportActionBar().hide();
        setContentView(binding.getRoot());

//        UsbManager usbManager = (UsbManager) getSystemService(Context.USB_SERVICE);
//        UsbDevice device = (UsbDevice) usbManager.getDeviceList().values();
//        int deviceDeviceId = device.getDeviceId();
//        Toast.makeText(this, device + " ddd", Toast.LENGTH_SHORT).show();
//        Toast.makeText(this, deviceDeviceId + " d id", Toast.LENGTH_SHORT).show();
//        Plants.device_id = deviceDeviceId;

        binding.layTimeAndDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                startActivity(new Intent(getBaseContext(), TimeAndDateActivity.class));
            }
        });
        binding.layCropsDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), CropsDetailsActivity.class));
            }
        });
        binding.layIrrigationProgram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), IrrigationTimeActivity.class));
            }
        });
        binding.layInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), InfoActivity.class));
            }
        });
        binding.layMeasurements.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), MeasurementsActivity.class));
            }
        });
        binding.laySetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), SettingActivity.class));
            }
        });
        binding.layDataLogger.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), DataLoggerActivity.class));
            }
        });
        binding.layScada.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), ScadaActivity.class));
            }
        });

    }

}