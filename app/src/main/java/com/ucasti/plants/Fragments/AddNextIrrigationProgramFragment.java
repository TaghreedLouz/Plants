package com.ucasti.plants.Fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.ucasti.plants.Activities.IrrigationTimeActivity;
import com.ucasti.plants.Adapters.FertilizerAdapter;
import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.Database.Program;
import com.ucasti.plants.Database.ProgramViewModel;
import com.ucasti.plants.Listeneres.FertilizerListener;
import com.ucasti.plants.Listeneres.IrrigationListener;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseFragment;
import com.ucasti.plants.databinding.FragmentAddNextIrrigationProgramBinding;

import java.util.ArrayList;
import java.util.List;

public class AddNextIrrigationProgramFragment extends Fragment {

    private static final String ARG_PROGRAM_ID = "programID";
    private static final String ARG_PROGRAM_NAME = "programName";
    private static final String ARG_START_IRRIGATION = "startIrrigation";
    private static final String ARG_START_IRRIGATION_TIME = "startIrrigationTime";
    private static final String ARG_END_IRRIGATION = "endIrrigation";
    private static final String ARG_END_IRRIGATION_TIME = "endIrrigationTime";
    private static final String ARG_NUM_OF_DAY = "numOfDay";
    private static final String ARG_IRRIGATION_CYCLE = "irrigationCycle";

    private static final String ARG_SOURCE_NEXT = "sourceNext";

    private static final String ARG_PROGRAM = "program";

    long programID;
    String programName;
    String startIrrigation;
    String startIrrigationTime;
    String endIrrigation;
    String endIrrigationTime;
    String numOfDay;
    String irrigationCycle;
    String sourceNext;

    Program program;

    IrrigationListener listener;


    List<Fertilizer> fertilizerList;

    FertilizerAdapter adapter;

    ProgramViewModel model;

    public AddNextIrrigationProgramFragment() {
        // Required empty public constructor
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (IrrigationListener) context;
    }

    public static AddNextIrrigationProgramFragment
    newInstance(long programID, String programName, String startIrrigation, String startIrrigationTime,
                String endIrrigation, String endIrrigationTime, String numOfDay, String irrigationCycle, String sourceNext,
                Program program) {
        AddNextIrrigationProgramFragment fragment = new AddNextIrrigationProgramFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_PROGRAM_ID, programID);
        args.putString(ARG_PROGRAM_NAME, programName);
        args.putString(ARG_START_IRRIGATION, startIrrigation);
        args.putString(ARG_START_IRRIGATION_TIME, startIrrigationTime);
        args.putString(ARG_END_IRRIGATION, endIrrigation);
        args.putString(ARG_END_IRRIGATION_TIME, endIrrigationTime);
        args.putString(ARG_NUM_OF_DAY, numOfDay);
        args.putString(ARG_IRRIGATION_CYCLE, irrigationCycle);
        args.putString(ARG_SOURCE_NEXT, sourceNext);
        args.putSerializable(ARG_PROGRAM, program);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            programID = getArguments().getLong(ARG_PROGRAM_ID);
            programName = getArguments().getString(ARG_PROGRAM_NAME);
            startIrrigation = getArguments().getString(ARG_START_IRRIGATION);
            startIrrigationTime = getArguments().getString(ARG_START_IRRIGATION_TIME);
            endIrrigation = getArguments().getString(ARG_END_IRRIGATION);
            endIrrigationTime = getArguments().getString(ARG_END_IRRIGATION_TIME);
            numOfDay = getArguments().getString(ARG_NUM_OF_DAY);
            irrigationCycle = getArguments().getString(ARG_IRRIGATION_CYCLE);
            sourceNext = getArguments().getString(ARG_SOURCE_NEXT);
            program = (Program) getArguments().getSerializable(ARG_PROGRAM);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        FragmentAddNextIrrigationProgramBinding binding = FragmentAddNextIrrigationProgramBinding.inflate(inflater, container, false);

        model = new ViewModelProvider(getActivity())
                .get(ProgramViewModel.class);

        fertilizerList = new ArrayList<>();


        if (sourceNext != null) {

            if (sourceNext.equals("editNext")) {

                if (program != null) {
                    //عملية التعديل
                    if (program.getQuantityOfWater() != null)
                        binding.etAmountOfWater.setText(program.getQuantityOfWater());
                    if (program.getTemperature() != null)
                        binding.etTemperature.setText(program.getTemperature());
                    if (program.getHumidity() != null)
                        binding.etHumidity.setText(program.getHumidity());
                    if (program.getPh() != null)
                        binding.etPH.setText(program.getPh());
                    if (program.getEc() != null)
                        binding.etTC.setText(program.getEc());
                }

                if (programID != -1) {
                    model.getAllFertilizerByProgramID(programID).observe(getActivity(), new Observer<List<Fertilizer>>() {
                        @Override
                        public void onChanged(List<Fertilizer> fertilizers) {
                            fertilizerList = fertilizers;
                            adapter = new FertilizerAdapter(fertilizerList, new FertilizerListener() {
                                @Override
                                public void onDelete(int position) {
                                    model.deleteFertilizer(fertilizers.get(position));
                                    fertilizerList.remove(fertilizerList.get(position));
                                    adapter.notifyItemRemoved(position);
                                    adapter.notifyItemRangeChanged(position, fertilizerList.size());
                                }
                            });
                            binding.rvFertilizer.setAdapter(adapter);
                            binding.rvFertilizer.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.VERTICAL, false));
                        }
                    });
                }
                binding.imgAddFertilizer.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String fertilizerType = binding.spFertilizerType.getSelectedItem().toString();
                        String fertilizerTypeQuantity = binding.etFertilizerTypeQuantity.getText().toString().trim();

                        if (!fertilizerTypeQuantity.isEmpty()) {
                            fertilizerList.add(new Fertilizer(fertilizerType, fertilizerTypeQuantity));
                            binding.etFertilizerTypeQuantity.setText("");
                            adapter.notifyDataSetChanged();
                        }
                    }
                });

            } else if (sourceNext.equals("addNext")) {

                binding.imgAddFertilizer.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String fertilizerType = binding.spFertilizerType.getSelectedItem().toString();
                        String fertilizerTypeQuantity = binding.etFertilizerTypeQuantity.getText().toString().trim();

                        if (!fertilizerTypeQuantity.isEmpty()) {
                            fertilizerList.add(new Fertilizer(fertilizerType, fertilizerTypeQuantity));
                            binding.etFertilizerTypeQuantity.setText("");
                        }

                        if (fertilizerList.size() != 0) {
                            adapter = new FertilizerAdapter(fertilizerList, new FertilizerListener() {
                                @Override
                                public void onDelete(int position) {
                                    fertilizerList.remove(fertilizerList.get(position));
                                    adapter.notifyItemRemoved(position);
                                    adapter.notifyItemRangeChanged(position, fertilizerList.size());
                                }
                            });
                            binding.rvFertilizer.setAdapter(adapter);
                            binding.rvFertilizer.setLayoutManager(new LinearLayoutManager(getActivity(), RecyclerView.VERTICAL, false));
                        }
                    }
                });

            }


        }

        binding.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (sourceNext.equals("addNext")) {

                    String amountOfWater = binding.etAmountOfWater.getText().toString().trim();
                    String temperature = binding.etTemperature.getText().toString().trim();
                    String humidity = binding.etHumidity.getText().toString().trim();
                    String ph = binding.etPH.getText().toString().trim();
                    String tc = binding.etTC.getText().toString().trim();

                    if (amountOfWater.isEmpty()) {
                        binding.etAmountOfWater.setError("قم بملء هذا الحقل");
                    } else if (temperature.isEmpty()) {
                        binding.etTemperature.setError("قم بملء هذا الحقل");
                    } else if (humidity.isEmpty()) {
                        binding.etHumidity.setError("قم بملء هذا الحقل");
                    } else if (ph.isEmpty()) {
                        binding.etPH.setError("قم بملء هذا الحقل");
                    } else if (tc.isEmpty()) {
                        binding.etTC.setError("قم بملء هذا الحقل");
                    } else {
                        Program program = new Program(programID, programName,
                                startIrrigation, startIrrigationTime, endIrrigation, endIrrigationTime, numOfDay,
                                irrigationCycle, amountOfWater, temperature, humidity, ph, tc);
                        updateProgram(program);
                        if (fertilizerList.size() > 0) {
                            for (int i = 0; i < fertilizerList.size(); i++) {
                                Fertilizer fertilizer = new Fertilizer(fertilizerList.get(i).getName(), fertilizerList.get(i).getQuantity(), programID);
                                addFertilizer(fertilizer);
                            }
                        }
                        getActivity().finish();
                    }

                } else if (sourceNext.equals("editNext")) {

                    String amountOfWater = binding.etAmountOfWater.getText().toString().trim();
                    String temperature = binding.etTemperature.getText().toString().trim();
                    String humidity = binding.etHumidity.getText().toString().trim();
                    String ph = binding.etPH.getText().toString().trim();
                    String tc = binding.etTC.getText().toString().trim();

                    if (amountOfWater.isEmpty()) {
                        binding.etAmountOfWater.setError("قم بملء هذا الحقل");
                    } else if (temperature.isEmpty()) {
                        binding.etTemperature.setError("قم بملء هذا الحقل");
                    } else if (humidity.isEmpty()) {
                        binding.etHumidity.setError("قم بملء هذا الحقل");
                    } else if (ph.isEmpty()) {
                        binding.etPH.setError("قم بملء هذا الحقل");
                    } else if (tc.isEmpty()) {
                        binding.etTC.setError("قم بملء هذا الحقل");
                    } else {
                        Program program = new Program(programID, programName,
                                startIrrigation, startIrrigationTime, endIrrigation, endIrrigationTime, numOfDay,
                                irrigationCycle, amountOfWater, temperature, humidity, ph, tc);
                        updateProgram(program);
                        // Delete All fertilizers for program id
                        model.deleteAllFertilizerByProgramId(programID);
                        //  model.insertFertilizer(fertilizerList.toArray(new Fertilizer[0]));
                        for (int i = 0; i < fertilizerList.size(); i++) {
                            Fertilizer fertilizer = new Fertilizer(fertilizerList.get(i).getName(), fertilizerList.get(i).getQuantity(), programID);
                            addFertilizer(fertilizer);
                        }
                        getActivity().finish();
                    }

                }
            }
        });

        binding.tvPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Program program1 = new Program(programID, programName, startIrrigation, startIrrigationTime, endIrrigation, endIrrigationTime, numOfDay, irrigationCycle, null, null, null, null, null);
                if (sourceNext.equals("addNext")) {
                    listener.onPreviousClick(program1, "addPrevious");
                } else if (sourceNext.equals("editNext")) {
                    listener.onPreviousClick(program1, "editPrevious");
                }
            }
        });

        return binding.getRoot();
    }

    private void addFertilizer(Fertilizer fertilizer) {
        model.insertFertilizer(fertilizer);
    }

    private void updateProgram(Program program) {
        model.updateProgram(program);
    }
}