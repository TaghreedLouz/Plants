package com.ucasti.plants.Activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Toast;
import android.widget.Toolbar;


//import com.hoho.android.usbserial.driver.UsbSerialDriver;
//import com.hoho.android.usbserial.driver.UsbSerialPort;
//import com.hoho.android.usbserial.driver.UsbSerialProber;
//import com.hoho.android.usbserial.util.SerialInputOutputManager;
import com.hoho.android.usbserial.driver.UsbSerialDriver;
import com.hoho.android.usbserial.driver.UsbSerialPort;
import com.hoho.android.usbserial.driver.UsbSerialProber;
import com.hoho.android.usbserial.util.SerialInputOutputManager;
import com.ucasti.plants.Fragments.DevicesFragment;
import com.ucasti.plants.Fragments.TerminalFragment;
import com.ucasti.plants.R;
import com.ucasti.plants.databinding.ActivityDataLoggerBinding;

import java.io.IOException;
import java.util.List;

public class DataLoggerActivity extends AppCompatActivity implements FragmentManager.OnBackStackChangedListener{

    ActivityDataLoggerBinding binding;

    int writeTimeout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDataLoggerBinding.inflate(getLayoutInflater());


//        // Make ActionBar transparent
//        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
//        SpannableString s = new SpannableString(getString(R.string.tvLogger));
//        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        getSupportActionBar().setTitle(s);
//        getSupportActionBar().setElevation(0);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
//
//        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
//        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
//        getSupportActionBar().setHomeAsUpIndicator(backArrow);
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportFragmentManager().addOnBackStackChangedListener(this);
        if (savedInstanceState == null)
            getSupportFragmentManager().beginTransaction().add(R.id.fragment, new DevicesFragment(), "devices").commit();
        else
            onBackStackChanged();

//
//        // خطوة 1: إيجاد وفتح الجهاز
//
//        // استرداد مدير USB
//        UsbManager manager = (UsbManager) getSystemService(Context.USB_SERVICE);
//
//        // العثور على جميع البرامج التشغيلة المتاحة من الأجهزة المتصلة
//        List<UsbSerialDriver> availableDrivers = UsbSerialProber.getDefaultProber().findAllDrivers(manager);
//        if (availableDrivers.isEmpty()) {
//            return;
//        }
//
//        // فتح اتصال بأول برنامج تشغيل متاح
//        UsbSerialDriver driver = availableDrivers.get(0);
//        UsbDeviceConnection connection = manager.openDevice(driver.getDevice());
//        if (connection == null) {
////         إضافة إدارة طلب إذن الوصول إلى الجهاز هنا
//            return;
//        }
//
//        // فتح منفذ التسلسل الخاص بالجهاز
//        UsbSerialPort port = driver.getPorts().get(0); // معظم الأجهزة لديها منفذ واحد فقط (منفذ 0)
//        try {
//            port.open(connection);
//            port.setParameters(115200, 8, UsbSerialPort.STOPBITS_1, UsbSerialPort.PARITY_NONE);
//
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//
//        // خطوة 2: القراءة والكتابة
//
//
//
//        binding.button.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                // الكتابة المباشرة
////                byte[] request = "Hello".getBytes();
//                byte[] request =  binding.editTextTextPersonName.getText().toString().getBytes();
//                writeTimeout = 1000;
//                try {
//                    port.write(request, writeTimeout);
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }
//                // قم بإرسال البيانات
//                String dataToSend = binding.editTextTextPersonName.getText().toString();
//                try {
//                    port.write(dataToSend.getBytes(), writeTimeout);
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }
//
//            }
//        });
//
//        // القراءة المباشرة
//        byte[] response = new byte[1024];
//        int readTimeout = 1000;
//        try {
//            int numBytesRead = port.read(response, readTimeout);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//
//        // الكتابة المباشرة والقراءة المستندة على الأحداث
//        SerialInputOutputManager usbIoManager = new SerialInputOutputManager(port, new SerialInputOutputManager.Listener() {
//            @Override
//            public void onNewData(byte[] data) {
//                // يتم استدعاءه عندما يتم استلام بيانات جديدة
//                runOnUiThread(() -> {
//                    // قم بمعالجة البيانات هنا
//                    binding.textView.setText(data.toString());
//
//                });
//            }
//
//            @Override
//            public void onRunError(Exception e) {
//                // يتم استدعاؤه عند حدوث خطأ في قراءة / كتابة البيانات
//                Toast.makeText(DataLoggerActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
//        usbIoManager.run();
//
//
//
//        // في النهاية، قم بإيقاف الاتصال وإغلاق المنفذ
//        try {
//            port.close();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }

    }
    @Override
    public void onBackStackChanged() {
        getSupportActionBar().setDisplayHomeAsUpEnabled(getSupportFragmentManager().getBackStackEntryCount()>0);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    protected void onNewIntent(Intent intent) {
        if("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(intent.getAction())) {
            TerminalFragment terminal = (TerminalFragment)getSupportFragmentManager().findFragmentByTag("terminal");
            if (terminal != null)
                terminal.status("USB device detected");
        }
        super.onNewIntent(intent);
    }

}