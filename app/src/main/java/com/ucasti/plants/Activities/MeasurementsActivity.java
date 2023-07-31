package com.ucasti.plants.Activities;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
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
import com.ucasti.plants.Adapters.MeasurementsValuesAdapter;
import com.ucasti.plants.Adapters.FlowRateFertilizerAdapter;
import com.ucasti.plants.Adapters.FlowRateQuantityAdapter;
import com.ucasti.plants.BuildConfig;
import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.Fragments.TerminalFragment;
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

    FlowRateQuantityAdapter flowRateQuantityAdapter;
    MeasurementsValuesAdapter fertilizerValuesAdapter;
    FlowRateFertilizerAdapter flowRateFertilizerAdapter;
    ActivityMeasurementsBinding binding;

    ArrayList<Fertilizer> fertilizerValuesList;
    ArrayList<Fertilizer> flowRateQuantityList;
    ArrayList<Fertilizer> flowRateFertilizerList;

    private static final int READ_WAIT_MILLIS = 2000;
    private boolean connected = false;

    private UsbSerialPort usbSerialPort;
    private ControlLines controlLines;
    private SerialInputOutputManager usbIoManager;
    private Handler mainLooper;
    private boolean withIoManager;
    private static final String INTENT_ACTION_GRANT_USB = BuildConfig.APPLICATION_ID + ".GRANT_USB";

    UsbDevice device;
    private int portNum = 0;
    private UsbPermission usbPermission = UsbPermission.Unknown;
    private BroadcastReceiver broadcastReceiver;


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

        fertilizerValuesList = new ArrayList<>();
        flowRateQuantityList = new ArrayList<>();
        flowRateFertilizerList = new ArrayList<>();

        fertilizerValuesList.add(new Fertilizer("fertilizer 1", "22", 1));
        fertilizerValuesList.add(new Fertilizer("fertilizer 2", "33 ", 1));
        fertilizerValuesList.add(new Fertilizer("fertilizer 3", "51 ", 1));

        flowRateQuantityList.add(new Fertilizer("Quantity 1", "22", 1));
        flowRateQuantityList.add(new Fertilizer("Quantity 2", "33", 1));

//        flowRateFertilizerList.add(new Fertilizer("flowRateFertilizer 1","56",1));
//        flowRateFertilizerList.add(new Fertilizer("flowRateFertilizer 2","35",1));
//        flowRateFertilizerList.add(new Fertilizer("flowRateFertilizer 3","20",1));
//        flowRateFertilizerList.add(new Fertilizer("flowRateFertilizer 4","48",1));

        fertilizerValuesAdapter = new MeasurementsValuesAdapter(fertilizerValuesList);
        binding.rvFertilizerValues.setAdapter(fertilizerValuesAdapter);
        binding.rvFertilizerValues.setLayoutManager(new LinearLayoutManager(MeasurementsActivity.this, RecyclerView.VERTICAL, false));

        flowRateQuantityAdapter = new FlowRateQuantityAdapter(flowRateQuantityList);
        binding.rvFlowRateQuantity.setAdapter(flowRateQuantityAdapter);
        binding.rvFlowRateQuantity.setLayoutManager(new LinearLayoutManager(MeasurementsActivity.this, RecyclerView.VERTICAL, false));

//        flowRateFertilizerAdapter = new FlowRateFertilizerAdapter(flowRateFertilizerList);
//        binding.rvFlowRateFertilizer.setAdapter(flowRateFertilizerAdapter);
//        binding.rvFlowRateFertilizer.setLayoutManager(new LinearLayoutManager(MeasurementsActivity.this, RecyclerView.VERTICAL, false));


//            read();

        controlLines = new ControlLines();

//        binding.tvTemperature.setOnClickListener(v -> read());
        if(withIoManager) {
//            receiveBtn.setVisibility(View.GONE);
        } else {
            binding.tvTemperature.setOnClickListener(v -> read());
        }
    }

    private void read() {
        if (!connected) {
            Toast.makeText(this, "not connected", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            byte[] buffer = new byte[8192];
            int len = usbSerialPort.read(buffer, READ_WAIT_MILLIS);
            receive(Arrays.copyOf(buffer, len));
        } catch (IOException e) {
            // when using read with timeout, USB bulkTransfer returns -1 on timeout _and_ errors
            // like connection loss, so there is typically no exception thrown here on error
            status("connection lost: " + e.getMessage());
            disconnect();
        }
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
        binding.tvPH.setText(spn);
    }

    private void receive(byte[] data) {
        SpannableStringBuilder spn = new SpannableStringBuilder();
        spn.append("receive " + data.length + " bytes\n");
        Log.d("myAppendingTesting", "receive: ");
        if (data.length > 0) {
//            List<String> packets = HexDump.parseHexPackage(data);
//            binding.tvTemperatureValue.setText(packets.get(0));
//            binding.tvHumidityValue.setText(packets.get(1));
            spn.append(HexDump.dumpHexString(data)).append("\n");
            binding.tvTc.append(spn);
        } else {
            Toast.makeText(this, "no data", Toast.LENGTH_SHORT).show();
        }
//            spn.append(HexDump.dumpHexString(data)).append("\n");
        binding.tvTc.append(spn);
    }

    class ControlLines {
        private static final int refreshInterval = 200; // msec

        private final Runnable runnable;

        ControlLines() {
            runnable = this::run; // w/o explicit Runnable, a new lambda would be created on each postDelayed, which would not be found again by removeCallbacks
        }
//        private final ToggleButton rtsBtn, ctsBtn, dtrBtn, dsrBtn, cdBtn, riBtn;

//        ControlLines(View view) {
//            runnable = this::run; // w/o explicit Runnable, a new lambda would be created on each postDelayed, which would not be found again by removeCallbacks
//
//            rtsBtn = view.findViewById(R.id.controlLineRts);
//            ctsBtn = view.findViewById(R.id.controlLineCts);
//            dtrBtn = view.findViewById(R.id.controlLineDtr);
//            dsrBtn = view.findViewById(R.id.controlLineDsr);
//            cdBtn = view.findViewById(R.id.controlLineCd);
//            riBtn = view.findViewById(R.id.controlLineRi);
//            rtsBtn.setOnClickListener(this::toggle);
//            dtrBtn.setOnClickListener(this::toggle);
//        }

        private void toggle(View v) {
            ToggleButton btn = (ToggleButton) v;
            if (!connected) {
                btn.setChecked(!btn.isChecked());
                Toast.makeText(getBaseContext(), "not connected", Toast.LENGTH_SHORT).show();
                return;
            }
            String ctrl = "";
//            try {
//                if (btn.equals(rtsBtn)) { ctrl = "RTS"; usbSerialPort.setRTS(btn.isChecked()); }
//                if (btn.equals(dtrBtn)) { ctrl = "DTR"; usbSerialPort.setDTR(btn.isChecked()); }
//            } catch (IOException e) {
//                status("set" + ctrl + "() failed: " + e.getMessage());
//            }
        }

        private void run() {
            if (!connected)
                return;
            try {
                EnumSet<UsbSerialPort.ControlLine> controlLines = usbSerialPort.getControlLines();
//                rtsBtn.setChecked(controlLines.contains(UsbSerialPort.ControlLine.RTS));
//                ctsBtn.setChecked(controlLines.contains(UsbSerialPort.ControlLine.CTS));
//                dtrBtn.setChecked(controlLines.contains(UsbSerialPort.ControlLine.DTR));
//                dsrBtn.setChecked(controlLines.contains(UsbSerialPort.ControlLine.DSR));
//                cdBtn.setChecked(controlLines.contains(UsbSerialPort.ControlLine.CD));
//                riBtn.setChecked(controlLines.contains(UsbSerialPort.ControlLine.RI));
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
//                if (!controlLines.contains(UsbSerialPort.ControlLine.RTS)) rtsBtn.setVisibility(View.INVISIBLE);
//                if (!controlLines.contains(UsbSerialPort.ControlLine.CTS)) ctsBtn.setVisibility(View.INVISIBLE);
//                if (!controlLines.contains(UsbSerialPort.ControlLine.DTR)) dtrBtn.setVisibility(View.INVISIBLE);
//                if (!controlLines.contains(UsbSerialPort.ControlLine.DSR)) dsrBtn.setVisibility(View.INVISIBLE);
//                if (!controlLines.contains(UsbSerialPort.ControlLine.CD))   cdBtn.setVisibility(View.INVISIBLE);
//                if (!controlLines.contains(UsbSerialPort.ControlLine.RI))   riBtn.setVisibility(View.INVISIBLE);
                run();
            } catch (IOException e) {
                Toast.makeText(MeasurementsActivity.this, "getSupportedControlLines() failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }

        void stop() {
            mainLooper.removeCallbacks(runnable);
//            rtsBtn.setChecked(false);
//            ctsBtn.setChecked(false);
//            dtrBtn.setChecked(false);
//            dsrBtn.setChecked(false);
//            cdBtn.setChecked(false);
//            riBtn.setChecked(false);
        }
    }

    // TODO: 7/31/2023 the problem is in this method and could be from the reciver  
    @Override
    public void onNewData(byte[] data) {
        Log.d("myAppendingTesting", "onNewData: ");

//        read();
//        Toast.makeText(this, "new data here", Toast.LENGTH_SHORT).show();
        mainLooper.post(() -> {
            receive(data);
        });
    }

    @Override
    public void onRunError(Exception e) {
        mainLooper.post(() -> {
            status("connection lost: " + e.getMessage());
            disconnect();
        });
    }


    private void connect() {
        UsbDevice device = null;
        Log.d("deviceIdTesting", "connect3: "+Plants.device_id);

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
            usbSerialPort.setParameters(57600, 8, 1, UsbSerialPort.PARITY_NONE);
            if (withIoManager) {
                usbIoManager = new SerialInputOutputManager(usbSerialPort, this);
                usbIoManager.start();
            }
            status("connected");
            connected = true;
            Toast.makeText(this, connected+"", Toast.LENGTH_SHORT).show();

            controlLines.start();
        } catch (Exception e) {
            Toast.makeText(this, "aa "+e.getMessage(), Toast.LENGTH_SHORT).show();
            status("connection failed: " + e.getMessage());
            disconnect();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        getBaseContext().registerReceiver(broadcastReceiver, new IntentFilter(INTENT_ACTION_GRANT_USB));

        if(usbPermission == UsbPermission.Unknown || usbPermission == UsbPermission.Granted)
            mainLooper.post(this::connect);
    }

    @Override
    public void onPause() {
        if(connected) {
            status("disconnected");
            disconnect();
        }
//        getBaseContext().unregisterReceiver(broadcastReceiver);
        super.onPause();
    }

}