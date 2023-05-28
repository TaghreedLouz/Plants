package com.ucasti.plants.Activities;

import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;

import com.ucasti.plants.Adapters.IrrigationProgramAdapter;
import com.ucasti.plants.Listeneres.ProgramListener;
import com.ucasti.plants.R;
import com.ucasti.plants.Utilities.BaseActivity;
import com.ucasti.plants.Database.Program;
import com.ucasti.plants.databinding.ActivityIrrigationTimeBinding;

import java.util.ArrayList;
import java.util.List;

public class IrrigationTimeActivity extends BaseActivity {
    ActivityIrrigationTimeBinding binding;
    List<Program> programList;
    IrrigationProgramAdapter adapter;
    Dialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityIrrigationTimeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        model.getAllProgram().observe(this, new Observer<List<Program>>() {
            @Override
            public void onChanged(List<Program> programs) {
                programList = programs;
                if (programs.size() != 0) {
                    adapter = new IrrigationProgramAdapter(programList, new ProgramListener() {
                        @Override
                        public void onDelete(int position) {
                            programList.remove(programList.get(position));
                            adapter.notifyItemRemoved(position);
                            adapter.notifyItemRangeChanged(position, programList.size());
                        }

                        @Override
                        public void onDetails(int position) {
                            dialog = new Dialog(IrrigationTimeActivity.this);
                            View dialogView = LayoutInflater.from(getApplicationContext()).inflate(R.layout.item_info, findViewById(R.id.info_dialog));
                            dialog.setContentView(dialogView);
                            dialog.show();

                            Button btn_ok = dialogView.findViewById(R.id.btn_ok);

                            btn_ok.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                }
                            });

                        }
                    });
                    binding.rc.setAdapter(adapter);
                    binding.rc.setLayoutManager(new LinearLayoutManager(getBaseContext(), RecyclerView.VERTICAL, false));
                }

            }
        });


        binding.btnAddProgram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(), AddIrrigationProgramActivity.class));
            }
        });
    }
}