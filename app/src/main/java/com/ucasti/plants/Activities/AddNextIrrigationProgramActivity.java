package com.ucasti.plants.Activities;

import android.content.Intent;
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

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ucasti.plants.Adapters.FertilizerAdapter;
import com.ucasti.plants.Database.Program;
import com.ucasti.plants.Database.ProgramViewModel;
import com.ucasti.plants.Listeneres.FertilizerListener;
import com.ucasti.plants.Listeneres.ProgramListener;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.databinding.ActivityAddNextIrrigationProgrameBinding;

import java.util.ArrayList;
import java.util.List;

public class AddNextIrrigationProgramActivity extends BaseActivity {
    ActivityAddNextIrrigationProgrameBinding binding;
    List<Fertilizer> fertilizerList;

    List<Fertilizer> newFertilizerList;

    FertilizerAdapter adapter;
    Intent intent2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddNextIrrigationProgrameBinding.inflate(getLayoutInflater());

        // Make ActionBar transparent
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
        SpannableString s = new SpannableString(getString(R.string.add_irrigation_program));
        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        getSupportActionBar().setTitle(s);
        getSupportActionBar().setElevation(0);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
        getSupportActionBar().setHomeAsUpIndicator(backArrow);

        setContentView(binding.getRoot());
        fertilizerList = new ArrayList<>();
        Intent intent = getIntent();
        intent2 = getIntent();
        newFertilizerList = new ArrayList<>();

        if (intent2.getStringExtra("sourceNext").equals("editNext")) {
            //عملية التعديل
            Program program = (Program) intent2.getSerializableExtra("program");
            binding.etAmountOfWater.setText(program.getQuantityOfWater());
            binding.etQuantityOfFertilizer.setText(program.getQuantityOfFertilizer());
            binding.etPH.setText(program.getPh());
            binding.etTC.setText(program.getEc());
            long programId = intent2.getLongExtra("programId", -1);

            if (programId != -1) {
                model.getAllFertilizerByProgramID(programId).observe(this, new Observer<List<Fertilizer>>() {
                    @Override
                    public void onChanged(List<Fertilizer> fertilizers) {
                        fertilizerList = fertilizers;
                        adapter = new FertilizerAdapter(fertilizerList, new FertilizerListener() {
                            @Override
                            public void onDelete(int position) {
                                /////////////////////
                                model.deleteFertilizer(fertilizers.get(position));
                                fertilizerList.remove(fertilizerList.get(position));
                                newFertilizerList.remove(newFertilizerList.get(position));
                                adapter.notifyItemRemoved(position);
                                adapter.notifyItemRangeChanged(position, fertilizerList.size());
                            }
                        });
                        binding.rvFertilizer.setAdapter(adapter);
                        binding.rvFertilizer.setLayoutManager(new LinearLayoutManager(getBaseContext(), RecyclerView.VERTICAL, false));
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
                        newFertilizerList.add(new Fertilizer(fertilizerType, fertilizerTypeQuantity));
                        binding.etFertilizerTypeQuantity.setText("");
                        adapter.notifyDataSetChanged();
                    }
                }
            });
        } else if (intent2.getStringExtra("sourceNext").equals("addNext")) {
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
                        binding.rvFertilizer.setLayoutManager(new LinearLayoutManager(getBaseContext(), RecyclerView.VERTICAL, false));
                    }
                }
            });

        }

        binding.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (intent2.getStringExtra("sourceNext").equals("addNext")) {
                    long programID = intent.getLongExtra("programID", -1);

                    Program program = new Program(programID, intent.getStringExtra("programName"),
                            intent.getStringExtra("startIrrigation"), intent.getStringExtra("startIrrigationTime"),
                            intent.getStringExtra("endIrrigation"), intent.getStringExtra("endIrrigationTime"),
                            intent.getStringExtra("numOfDay"), intent.getStringExtra("irrigationCycle"),
                            binding.etAmountOfWater.getText().toString().trim(), binding.etQuantityOfFertilizer.getText().toString().trim(),
                            binding.etPH.getText().toString().trim(), binding.etTC.getText().toString().trim());
                    updateProgram(program);
                ////////////////////////////////////
                    for (int i = 0; i < fertilizerList.size(); i++) {
                        Fertilizer fertilizer = new Fertilizer(fertilizerList.get(i).getName(), fertilizerList.get(i).getQuantity(), programID);
                        addFertilizer(fertilizer);
                    }

                } else if (intent2.getStringExtra("sourceNext").equals("editNext")) {
                    long programID = intent.getLongExtra("programID", -1);

                    Program program = new Program(programID, intent.getStringExtra("programName"),
                            intent.getStringExtra("startIrrigation"), intent.getStringExtra("startIrrigationTime"),
                            intent.getStringExtra("endIrrigation"), intent.getStringExtra("endIrrigationTime"),
                            intent.getStringExtra("numOfDay"), intent.getStringExtra("irrigationCycle"),
                            binding.etAmountOfWater.getText().toString().trim(), binding.etQuantityOfFertilizer.getText().toString().trim(),
                            binding.etPH.getText().toString().trim(), binding.etTC.getText().toString().trim());
                    updateProgram(program);

                    // Delete All fertilizers for program id

          //          model.deleteAllFertByProgramId(programID);
model.insertFertilizer(fertilizerList.toArray(new Fertilizer[0]));
//                    for (int i = 0; i < newFertilizerList.size(); i++) {
//                        Fertilizer fertilizer = new Fertilizer(newFertilizerList.get(i).getName(), newFertilizerList.get(i).getQuantity(), programID);
//                        addFertilizer(fertilizer);
//                    }
                }


                // finishAffinity();
                startActivity(new Intent(getBaseContext(), IrrigationTimeActivity.class));
//                AddIrrigationProgramActivity
                finish();
            }
        });
    }

    private void addFertilizer(Fertilizer fertilizer) {
        model.insertFertilizer(fertilizer);
    }

    private void updateProgram(Program program) {
        model.updateProgram(program);
    }

}