package com.ucasti.plants.Fragments;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Toast;

import com.hoho.android.usbserial.driver.UsbSerialDriver;
import com.hoho.android.usbserial.driver.UsbSerialPort;
import com.hoho.android.usbserial.driver.UsbSerialProber;
import com.hoho.android.usbserial.util.SerialInputOutputManager;
import com.ucasti.plants.Activities.MeasurementsActivity;
import com.ucasti.plants.BuildConfig;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.CustomProber;
import com.ucasti.plants.Utilities.HexDump;
import com.ucasti.plants.Utilities.Plants;
import com.ucasti.plants.databinding.FragmentTabsBinding;

import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;


public class TabsFragment extends Fragment implements SerialInputOutputManager.Listener {
    private enum UsbPermission {Unknown, Requested, Granted, Denied}

    private static final String ARG_PARAM1 = "param1";
    private String mParam1;
    byte output = 0x00;
    private ControlLines controlLines;

    public TabsFragment() {
        // Required empty public constructor
    }

    private boolean connected = false;
    private UsbSerialPort usbSerialPort;
    private Handler mainLooper;
    private SerialInputOutputManager usbIoManager;
    private int portNum = 0;
    private UsbPermission usbPermission = UsbPermission.Unknown;
    private BroadcastReceiver broadcastReceiver;
    private static final String INTENT_ACTION_GRANT_USB = BuildConfig.APPLICATION_ID + ".GRANT_USB";
    private static final int WRITE_WAIT_MILLIS = 2000;


    public static TabsFragment newInstance(String param1) {
        TabsFragment fragment = new TabsFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
        }
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentTabsBinding binding = FragmentTabsBinding.inflate(inflater, container, false);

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

        if (mParam1.equals("automatic")) {
            binding.swAriValve.setEnabled(false);
            binding.swFertiPump.setEnabled(false);
            binding.swMainPump.setEnabled(false);
            binding.swFertilizer1.setEnabled(false);
            binding.swFertilizer2.setEnabled(false);
            binding.swFertilizer3.setEnabled(false);
        }


        binding.swMainPump.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean state) {
                if (state) {
                    output = (byte) (output | 0x01);
                } else {
                    output = (byte) (output & 0xFE);
                }
                byte[] packet = new byte[]{
                        (byte) 0xff, (byte) 0xfe,
                        output,
                        (byte) 0xff, (byte) 0xfa
                };
                send(packet);
            }
        });

        binding.swFertiPump.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean state) {
                if (state) {
                    output = (byte) (output | 0x02);
                } else {
                    output = (byte) (output & 0xFD);
                }
                byte[] packet = new byte[]{
                        (byte) 0xff, (byte) 0xfe,
                        output,
                        (byte) 0xff, (byte) 0xfa
                };
                send(packet);
            }
        });

        binding.swAriValve.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean state) {
                if (state) {
                    output = (byte) (output | 0x04);
                } else {
                    output = (byte) (output & 0xFB);
                }
                byte[] packet = new byte[]{
                        (byte) 0xff, (byte) 0xfe,
                        output,
                        (byte) 0xff, (byte) 0xfa
                };
                send(packet);
            }
        });

        binding.swFertilizer1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean state) {
                if (state) {
                    output = (byte) (output | 0x08);
                } else {
                    output = (byte) (output & 0xF7);
                }
                byte[] packet = new byte[]{
                        (byte) 0xff, (byte) 0xfe,
                        output,
                        (byte) 0xff, (byte) 0xfa
                };
                send(packet);
            }
        });

        binding.swFertilizer2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean state) {
                if (state) {
                    output = (byte) (output | 0x10);
                } else {
                    output = (byte) (output & 0xEF);
                }
                byte[] packet = new byte[]{
                        (byte) 0xff, (byte) 0xfe,
                        output,
                        (byte) 0xff, (byte) 0xfa
                };
                send(packet);
            }
        });

        binding.swFertilizer3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean state) {
                if (state) {
                    output = (byte) (output | 0x20);
                } else {
                    output = (byte) (output & 0xDF);
                }
                byte[] packet = new byte[]{
                        (byte) 0xff, (byte) 0xfe,
                        output,
                        (byte) 0xff, (byte) 0xfa
                };
                send(packet);
            }
        });

        return binding.getRoot();
    }

    private void send(byte[] data) {
        if (!connected) {
            Toast.makeText(getActivity(), "not connected", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            usbSerialPort.write(data, WRITE_WAIT_MILLIS);
        } catch (Exception e) {
            onRunError(e);
        }
    }

    @Override
    public void onNewData(byte[] data) {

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

        UsbManager usbManager = (UsbManager) requireContext().getSystemService(Context.USB_SERVICE);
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
            PendingIntent usbPermissionIntent = PendingIntent.getBroadcast(getContext(), 0, new Intent(INTENT_ACTION_GRANT_USB), flags);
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
        Toast.makeText(getContext(), spn, Toast.LENGTH_SHORT).show();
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
                Toast.makeText(getContext(), "getSupportedControlLines() failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }

        void stop() {
            mainLooper.removeCallbacks(runnable);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        getActivity().registerReceiver(broadcastReceiver, new IntentFilter(INTENT_ACTION_GRANT_USB));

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