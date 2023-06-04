package com.ucasti.plants.Fragments;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.Calendar;

import com.ucasti.plants.Database.Program;
import com.ucasti.plants.Database.ProgramViewModel;
import com.ucasti.plants.Listeneres.IrrigationListener;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseFragment;
import com.wdullaer.materialdatetimepicker.date.DatePickerDialog;
import com.ucasti.plants.databinding.FragmentAddIrrigationProgramBinding;
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog;


public class AddIrrigationProgramFragment extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    IrrigationListener listener;
     ProgramViewModel model;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (IrrigationListener) context;
    }

    private String mParam1;
    private String mParam2;
    Intent intent;

    public AddIrrigationProgramFragment() {
        // Required empty public constructor
    }

    public static AddIrrigationProgramFragment newInstance(String param1, String param2) {
        AddIrrigationProgramFragment fragment = new AddIrrigationProgramFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        FragmentAddIrrigationProgramBinding binding = FragmentAddIrrigationProgramBinding.inflate(inflater, container, false);
        Context context = getContext().getApplicationContext();
        Resources resources = context.getResources();

        model = new ViewModelProvider(getActivity())
                .get(ProgramViewModel.class);
        intent = getActivity().getIntent();

        if (intent.getStringExtra("source").equals("edit")) {
            Program program = (Program) intent.getSerializableExtra("program");
            binding.etProgramName.setText(program.getName());
            binding.etStartIrrigation.setText(program.getStartIrrigation());
            binding.etStartIrrigationTime.setText(program.getEndIrrigationTime());
            binding.etEndIrrigation.setText(program.getEndIrrigation());
            binding.etEndIrrigationTime.setText(program.getEndIrrigationTime());
            binding.etNumOfDay.setText(program.getNumberOfDay());
        }
        binding.tvNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String programName = binding.etProgramName.getText().toString().trim();
                String startIrrigation = binding.etStartIrrigation.getText().toString().trim();
                String startIrrigationTime = binding.etStartIrrigationTime.getText().toString().trim();
                String endIrrigation = binding.etEndIrrigation.getText().toString().trim();
                String endIrrigationTime = binding.etEndIrrigationTime.getText().toString().trim();
                String numOfDay = binding.etNumOfDay.getText().toString().trim();
                String irrigationCycle = binding.spIrrigationCycle.getSelectedItem().toString();

                if (programName.isEmpty()) {
                    binding.etProgramName.setError("قم بملء هذا الحق");
                } else if (startIrrigation.isEmpty()) {
                    binding.etStartIrrigation.setError("قم بملء هذا الحق");
                } else if (startIrrigationTime.isEmpty()) {
                    binding.etStartIrrigationTime.setError("قم بملء هذا الحق");
                } else if (endIrrigation.isEmpty()) {
                    binding.etEndIrrigation.setError("قم بملء هذا الحق");
                } else if (endIrrigationTime.isEmpty()) {
                    binding.etEndIrrigationTime.setError("قم بملء هذا الحق");
                } else if (numOfDay.isEmpty()) {
                    binding.etNumOfDay.setError("قم بملء هذا الحق");
                } else {
                    if (intent.getStringExtra("source").equals("add")) {
                        Program program = new Program(programName,
                                startIrrigation, startIrrigationTime,
                                endIrrigation, endIrrigationTime,
                                numOfDay, irrigationCycle,
                                "", "", "", "");
                        long programID = model.insertProgram(program);
                        listener.onSendDate(programID,programName,startIrrigation,
                                startIrrigationTime,endIrrigation,endIrrigationTime,numOfDay,irrigationCycle,"addNext",null);
//                        Intent intent1 = new Intent(getActivity(), AddNextIrrigationProgramActivity.class);
//                        intent1.putExtra("programID", programID);
//                        intent1.putExtra("programName", programName);
//                        intent1.putExtra("startIrrigation", startIrrigation);
//                        intent1.putExtra("startIrrigationTime", startIrrigationTime);
//                        intent1.putExtra("endIrrigation", endIrrigation);
//                        intent1.putExtra("endIrrigationTime", endIrrigationTime);
//                        intent1.putExtra("numOfDay", numOfDay);
//                        intent1.putExtra("irrigationCycle", irrigationCycle);
//                        intent1.putExtra("sourceNext", "addNext");
//                        startActivity(intent1);
                    }
                    else if (intent.getStringExtra("source").equals("edit")) {
//                        Intent intent1 = new Intent(getActivity(), AddNextIrrigationProgramActivity.class);

                        Program program = (Program) intent.getSerializableExtra("program");

                        listener.onSendDate(program.getProgramId(),programName,startIrrigation,
                                startIrrigationTime,endIrrigation,endIrrigationTime,numOfDay,irrigationCycle,"editNext",program);
//                        intent1.putExtra("programID", program.getProgramId());
//                        intent1.putExtra("programName", programName);
//                        intent1.putExtra("startIrrigation", startIrrigation);
//                        intent1.putExtra("startIrrigationTime", startIrrigationTime);
//                        intent1.putExtra("endIrrigation", endIrrigation);
//                        intent1.putExtra("endIrrigationTime", endIrrigationTime);
//                        intent1.putExtra("numOfDay", numOfDay);
//                        intent1.putExtra("irrigationCycle", irrigationCycle);
//                        intent1.putExtra("sourceNext", "editNext");
//                        intent1.putExtra("program", program);
//                        intent1.putExtra("programId", intent.getLongExtra("programId", -1));
//                        startActivity(intent1);
                    }

                }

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
                dpd.show(getActivity().getSupportFragmentManager(), "DatePickerDialog");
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
                dpd.show(getActivity().getSupportFragmentManager(), "DatePickerDialog");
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
                                binding.etEndIrrigationTime.setText(time);

                            }
                        },
                        now.get(Calendar.HOUR_OF_DAY), // Initial year selection
                        now.get(Calendar.MINUTE),
                        false
                );
                timePickerDialog.show(getActivity().getSupportFragmentManager(), "timePickerDialog");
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
                timePickerDialog.show(getActivity().getSupportFragmentManager(), "timePickerDialog");
            }
        });


        return binding.getRoot();
    }
}
