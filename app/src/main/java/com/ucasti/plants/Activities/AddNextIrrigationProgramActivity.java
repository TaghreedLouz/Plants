package com.ucasti.plants.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ucasti.plants.Adapters.FertilizerAdapter;
import com.ucasti.plants.Database.Program;
import com.ucasti.plants.Database.ProgramViewModel;
import com.ucasti.plants.Listeneres.ProgramListener;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.databinding.ActivityAddNextIrrigationProgrameBinding;

import java.util.ArrayList;
import java.util.List;

public class AddNextIrrigationProgramActivity extends BaseActivity {
    ActivityAddNextIrrigationProgrameBinding binding;
    List<Fertilizer> fertilizerList;

    FertilizerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddNextIrrigationProgrameBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        fertilizerList = new ArrayList<>();
        Intent intent = getIntent();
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
                    adapter = new FertilizerAdapter(fertilizerList, new ProgramListener() {
                        @Override
                        public void onDelete(int position) {
                            fertilizerList.remove(fertilizerList.get(position));
                            adapter.notifyItemRemoved(position);
                            adapter.notifyItemRangeChanged(position, fertilizerList.size());
                        }

                        @Override
                        public void onDetails(int position) {

                        }
                    });
                    binding.rvFertilizer.setAdapter(adapter);
                    binding.rvFertilizer.setLayoutManager(new LinearLayoutManager(getBaseContext(), RecyclerView.VERTICAL, false));
                }
            }
        });

        binding.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                long programID = intent.getLongExtra("programID", -1);

                Program program = new Program(programID,intent.getStringExtra("programName"),
                        intent.getStringExtra("startIrrigation"), intent.getStringExtra("startIrrigationTime"),
                        intent.getStringExtra("endIrrigation"), intent.getStringExtra("endIrrigationTime"),
                        intent.getStringExtra("numOfDay"), intent.getStringExtra("irrigationCycle"),
                        binding.etAmountOfWater.getText().toString().trim(), binding.etQuantityOfFertilizer.getText().toString().trim(),
                        binding.etPH.getText().toString().trim(), binding.etTC.getText().toString().trim());
                updateProgram(program);
                for (int i = 0; i < fertilizerList.size(); i++) {
                    Fertilizer fertilizer = new Fertilizer(fertilizerList.get(i).getName(), fertilizerList.get(i).getQuantity(), programID);
                    addFertilizer(fertilizer);
                }
               // finishAffinity();
                startActivity(new Intent(getBaseContext(),IrrigationTimeActivity.class));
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