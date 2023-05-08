package com.ucasti.plants.Activities;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.ucasti.plants.Adapters.IrrigationProgramAdapter;
import com.ucasti.plants.Listeneres.ProgramListener;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.Utilities.Program;
import com.ucasti.plants.databinding.ActivityIrrigationTimeBinding;

import java.util.ArrayList;
import java.util.List;

public class IrrigationTimeActivity extends BaseActivity {
    ActivityIrrigationTimeBinding binding;
    List<Program> programList;
    IrrigationProgramAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityIrrigationTimeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        programList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            programList.add(new Program("برنامج" + i));
        }

        adapter = new IrrigationProgramAdapter(programList, new ProgramListener() {
            @Override
            public void onDelete(int position) {
                programList.remove(programList.get(position));
                adapter.notifyItemRemoved(position);
                adapter.notifyItemRangeChanged(position, programList.size());
            }
        });
        binding.rc.setAdapter(adapter);
        binding.rc.setLayoutManager(new LinearLayoutManager(getBaseContext(), RecyclerView.VERTICAL, false));
    }
}