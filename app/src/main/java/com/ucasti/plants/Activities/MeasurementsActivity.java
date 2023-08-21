package com.ucasti.plants.Activities;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import android.widget.ToggleButton;

import com.hoho.android.usbserial.driver.UsbSerialDriver;
import com.hoho.android.usbserial.driver.UsbSerialPort;
import com.hoho.android.usbserial.driver.UsbSerialProber;
import com.hoho.android.usbserial.util.SerialInputOutputManager;
import com.ucasti.plants.BuildConfig;
import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.Utilities.CustomProber;
import com.ucasti.plants.Utilities.HexDump;
import com.ucasti.plants.Utilities.Plants;
import com.ucasti.plants.databinding.ActivityMeasurementsBinding;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;

public class MeasurementsActivity extends BaseActivity implements SerialInputOutputManager.Listener {
    private enum UsbPermission {Unknown, Requested, Granted, Denied}

    ActivityMeasurementsBinding binding;

    private boolean connected = false;

    private UsbSerialPort usbSerialPort;
    private ControlLines controlLines;
    private SerialInputOutputManager usbIoManager;
    private Handler mainLooper;
    private static final String INTENT_ACTION_GRANT_USB = BuildConfig.APPLICATION_ID + ".GRANT_USB";

    private int portNum = 0;
    private UsbPermission usbPermission = UsbPermission.Unknown;
    private BroadcastReceiver broadcastReceiver;

    SharedPreferences sp;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMeasurementsBinding.inflate(getLayoutInflater());
//        SerialInputOutputManager.Listener  listener = new SerialInputOutputManager.Listener() {
//            @Override
//            public void onNewData(byte[] data) {
//                Log.d("myAppendingTesting", "onNewData: 22");
//            }
//
//            @Override
//            public void onRunError(Exception e) {
//
//            }
//        };
        // Make ActionBar transparent
//        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
//        SpannableString s = new SpannableString(getString(R.string.Measurements));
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

        broadcastReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                if (INTENT_ACTION_GRANT_USB.equals(intent.getAction())) {
                    usbPermission = intent.getBooleanExtra(UsbManager.EXTRA_PERMISSION_GRANTED, false)
                            ? UsbPermission.Granted : UsbPermission.Denied;
                    connect();
                }
            }
        };
        mainLooper = new Handler(Looper.getMainLooper());

        controlLines = new ControlLines();

    }

    private void disconnect() {
        connected = false;
        controlLines.stop();
        if (usbIoManager != null) {
            usbIoManager.setListener(null);
            usbIoManager.stop();
        }
        usbIoManager = null;
        try {
            usbSerialPort.close();
        } catch (IOException ignored) {
        }
        usbSerialPort = null;
    }

    public void status(String str) {
        SpannableStringBuilder spn = new SpannableStringBuilder(str + '\n');
        spn.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.teal_700)), 0, spn.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        binding.tvPH.setText(spn);
        Toast.makeText(this, spn, Toast.LENGTH_SHORT).show();
    }

    String lastResult = "";

    private void receive(byte[] data) {
        SpannableStringBuilder spn = new SpannableStringBuilder();
//        spn.append("receive " + data.length + " bytes\n");
        Log.d("myAppendingTesting", "receive: " + data.length);
        if (data.length > 0) {
//            List<String> packets = HexDump.parseHexPackage(data);
//            binding.tvTemperatureValue.setText(packets.get(0));
//            binding.tvHumidityValue.setText(packets.get(1));

            for (int i = 0; i < data.length; i++) {
                lastResult += String.format("%02X ", data[i]);
//              spn.append(HexDump.dumpHexString(data));
            }

            Log.d("lastResultc", lastResult);

            lastResult = removeSpaces(lastResult);

            // قم بتقسيم النص إلى كل حرفين معًا
            String[] splitText = splitTextIntoPairs(lastResult);

            // أعرض المصفوفة النصية في TextView
            StringBuilder result = new StringBuilder();
            for (String pair : splitText) {
                result.append(pair).append(" ");
            }

//            Log.d("arwaTest", splitText.length + " len ");
//
//            for (int i = 0; i < splitText.length; i++) {
//                Log.d("arwaTest", splitText[i] + " index = " + i);
//            }

//            binding.tvNPK.setText(result.toString());

            int[] decimalArray = hexArrayToDecimal(splitText);
            for (int i = 0; i < decimalArray.length; i++) {
                Log.d("arwaTesth", decimalArray[i] + " index = " + i);
            }

            if (decimalArray.length >= 21) {
//                binding.tvTc.setText(lastResult + " , " + lastResult.length());
                binding.tvFlowRateMainWaterLineValue.setText(String.valueOf(decimalArray[2]));
                binding.tvFlowRateMainWaterLineLiter.setText(String.valueOf(decimalArray[3]));
                binding.tvFertilizerNFlowMeterValue.setText(String.valueOf(decimalArray[4]));
                binding.tvFertilizerNQuantityValue.setText(String.valueOf(decimalArray[5]));
                binding.tvFertilizerPFlowMeterValue.setText(String.valueOf(decimalArray[6]));
                binding.tvFertilizerPQuantityValue.setText(String.valueOf(decimalArray[7]));
                binding.tvFertilizerKFlowMeterValue.setText(String.valueOf(decimalArray[8]));
                binding.tvFertilizerKQuantityValue.setText(String.valueOf(decimalArray[9]));
                binding.tvTemperatureInsideValue.setText(String.valueOf(decimalArray[10]));
                binding.tvTemperatureOutsideValue.setText(String.valueOf(decimalArray[11]));
                binding.tvHumidityInsideValue.setText(String.valueOf(decimalArray[12]));
                binding.tvHumidityOutsideValue.setText(String.valueOf(decimalArray[13]));
                binding.tvPHValue.setText(String.valueOf(decimalArray[14]));
                binding.tvTcValue.setText(String.valueOf(decimalArray[15]));
                binding.tvNValue.setText(String.valueOf(decimalArray[16]));
                binding.tvPValue.setText(String.valueOf(decimalArray[17]));
                binding.tvKValue.setText(String.valueOf(decimalArray[18]));
                lastResult = "";
            }


        } else {
            Toast.makeText(this, "no data", Toast.LENGTH_SHORT).show();
        }
//            spn.append(HexDump.dumpHexString(data)).append("\n");
//        binding.tvTc.append(spn);
    }


    public static int[] hexArrayToDecimal(String[] hexArray) {
        int[] decimalArray = new int[hexArray.length];

        for (int i = 0; i < hexArray.length; i++) {
            String hexValue = hexArray[i];
            int decimalValue = 0;

            for (int j = 0; j < hexValue.length(); j++) {
                char hexChar = hexValue.charAt(j);
                int digit = Character.digit(hexChar, 16);
                decimalValue = decimalValue * 16 + digit;
            }

            decimalArray[i] = decimalValue;
        }

        return decimalArray;
    }

    public String removeSpaces(String input) {
        return input.replaceAll(" ", "");
    }

    public String[] splitTextIntoPairs(String input) {

        int length = input.length();
        int pairCount = (length + 1) / 2; // عدد الأزواج الناتجة

        // إنشاء المصفوفة النصية لتخزين الأزواج
        String[] pairs = new String[pairCount];

        // قسّم النص إلى أزواج
        for (int i = 0; i < pairCount; i++) {
            int start = i * 2;
            int end = Math.min(start + 2, length);
            pairs[i] = input.substring(start, end);
        }

        return pairs;
    }

    class ControlLines {
        private static final int refreshInterval = 200; // msec

        private final Runnable runnable;

        ControlLines() {
            runnable = this::run; // w/o explicit Runnable, a new lambda would be created on each postDelayed, which would not be found again by removeCallbacks
        }

        private void run() {
            if (!connected)
                return;
            try {
                EnumSet<UsbSerialPort.ControlLine> controlLines = usbSerialPort.getControlLines();
                mainLooper.postDelayed(runnable, refreshInterval);
            } catch (IOException e) {
                status("getControlLines() failed: " + e.getMessage() + " -> stopped control line refresh");
            }
        }

        void start() {
            if (!connected)
                return;
            try {
                EnumSet<UsbSerialPort.ControlLine> controlLines = usbSerialPort.getSupportedControlLines();
                run();
            } catch (IOException e) {
                Toast.makeText(MeasurementsActivity.this, "getSupportedControlLines() failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }

        void stop() {
            mainLooper.removeCallbacks(runnable);
        }
    }

    @Override
    public void onNewData(byte[] data) {
        Log.d("myAppendingTesting", "onNewData: " + data.length);
        mainLooper.post(() -> {
            receive(data);
        });
    }

    @Override
    public void onRunError(Exception e) {
        Log.d("myAppendingTesting", "onRunError: ");
        mainLooper.post(() -> {
            status("connection lost: " + e.getMessage());
//            disconnect();
        });
    }


    private void connect() {
        UsbDevice device = null;
        Log.d("deviceIdTesting", "connect3: " + Plants.device_id);

        UsbManager usbManager = (UsbManager) getSystemService(Context.USB_SERVICE);
        for (UsbDevice v : usbManager.getDeviceList().values())
            if (v.getDeviceId() ==
                    Plants.device_id)
                device = v;
        if (device == null) {
            status("connection failed: device not found");
            return;
        }
        UsbSerialDriver driver = UsbSerialProber.getDefaultProber().probeDevice(device);
        if (driver == null) {
            driver = CustomProber.getCustomProber().probeDevice(device);
        }
        if (driver == null) {
            status("connection failed: no driver for device");
            return;
        }
        if (driver.getPorts().size() < portNum) {
            status("connection failed: not enough ports at device");
            return;
        }
        usbSerialPort = driver.getPorts().get(portNum);
        UsbDeviceConnection usbConnection = usbManager.openDevice(driver.getDevice());
        if (usbConnection == null && usbPermission == UsbPermission.Unknown && !usbManager.hasPermission(driver.getDevice())) {
            usbPermission = UsbPermission.Requested;
            int flags = Build.VERSION.SDK_INT >= Build.VERSION_CODES.M ? PendingIntent.FLAG_MUTABLE : 0;
            PendingIntent usbPermissionIntent = PendingIntent.getBroadcast(this, 0, new Intent(INTENT_ACTION_GRANT_USB), flags);
            usbManager.requestPermission(driver.getDevice(), usbPermissionIntent);
            return;
        }
        if (usbConnection == null) {
            if (!usbManager.hasPermission(driver.getDevice()))
                status("connection failed: permission denied");
            else
                status("connection failed: open failed");
            return;
        }

        try {
            usbSerialPort.open(usbConnection);
            usbSerialPort.setParameters(19200, 8, 1, UsbSerialPort.PARITY_NONE);
            // TODO: 8/2/2023 Change the true and return ot to withIoManager
            if (Plants.withIoManager) {
                usbIoManager = new SerialInputOutputManager(usbSerialPort, this);
                usbIoManager.start();
            }
            status("connected");
            connected = true;

            controlLines.start();
        } catch (Exception e) {
            status("connection failed: " + e.getMessage());
            disconnect();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        getBaseContext().registerReceiver(broadcastReceiver, new IntentFilter(INTENT_ACTION_GRANT_USB));

        if (usbPermission == UsbPermission.Unknown || usbPermission == UsbPermission.Granted)
            mainLooper.post(this::connect);
    }

    @Override
    public void onPause() {
        if (connected) {
            status("disconnected");
            disconnect();
        }
//        getBaseContext().unregisterReceiver(broadcastReceiver);
        super.onPause();
    }

}