package com.ucasti.plants.Activities;

import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.ucasti.plants.Adapters.IrrigationProgramAdapter;
import com.ucasti.plants.Database.Fertilizer;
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
    List<Fertilizer> fertilizerProgram;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Make ActionBar transparent
//        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#FFE4FBC9")));
//        SpannableString s = new SpannableString(getString(R.string.irrigation_program));
//        s.setSpan(new ForegroundColorSpan(Color.parseColor("#3F9342")), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        getSupportActionBar().setTitle(s);
//        getSupportActionBar().setElevation(0);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
//        Drawable backArrow = getResources().getDrawable(R.drawable.ic_arrow_back);
//        backArrow.setColorFilter(getResources().getColor(R.color.green), PorterDuff.Mode.SRC_ATOP);
//        getSupportActionBar().setHomeAsUpIndicator(backArrow);


        binding = ActivityIrrigationTimeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        fertilizerProgram = new ArrayList<>();

        model.getAllProgram().observe(this, new Observer<List<Program>>() {
            @Override
            public void onChanged(List<Program> programs) {
                programList = programs;
                if (programs.size() != 0) {
                    adapter = new IrrigationProgramAdapter(programList, new ProgramListener() {
                        @Override
                        public void onDelete(int position) {
                            model.deleteProgram(programList.get(position));
                        }

                        @Override
                        public void onDetails(int position) {
                            dialog = new Dialog(IrrigationTimeActivity.this);
                            View dialogView = LayoutInflater.from(getApplicationContext()).inflate(R.layout.item_info, findViewById(R.id.info_dialog));
                            dialog.setContentView(dialogView);
                            dialog.show();

                            Button btn_ok = dialogView.findViewById(R.id.btn_ok);
                            TextView tvProgramName = dialogView.findViewById(R.id.tvProgramName);
                            TextView tvStartIrrigation = dialogView.findViewById(R.id.tvStartIrrigation);
                            TextView tvEndIrrigation = dialogView.findViewById(R.id.tvEndIrrigation);
                            TextView tvNumOfDay = dialogView.findViewById(R.id.tvNumOfDay);
                            TextView tvIrrigationCycle = dialogView.findViewById(R.id.tvIrrigationCycle);
                            TextView tvQuantityOfWater = dialogView.findViewById(R.id.tvQuantityOfWater);
                            TextView tvQuantityOfFertilizer = dialogView.findViewById(R.id.tvQuantityOfFertilizer);
                            TextView tvPH = dialogView.findViewById(R.id.tvPH);
                            TextView tvTC = dialogView.findViewById(R.id.tvTC);
                            TextView tvFertilizerType = dialogView.findViewById(R.id.tvFertilizerType);
                            TextView tvFertilizerTypeQuantity = dialogView.findViewById(R.id.tvFertilizerTypeQuantity);

                            Program program = programList.get(position);
                            tvProgramName.append(" : " + program.getName());
                            tvStartIrrigation.append(" : " + program.getStartIrrigation() + " , " + program.getStartIrrigationTime());
                            tvEndIrrigation.append(" : " + program.getEndIrrigation() + " , " + program.getEndIrrigationTime());
                            tvNumOfDay.append(" : " + program.getNumberOfDay());
                            tvIrrigationCycle.append(" : " + program.getIrrigationCycle());
                            tvQuantityOfWater.append(" : " + program.getQuantityOfWater());
                            tvQuantityOfFertilizer.append(" : " + program.getTemperature());
                            tvPH.append(" : " + program.getPh());
                            tvTC.append(" : " + program.getEc());

                            model.getAllFertilizerByProgramID(program.getProgramId()).observe(IrrigationTimeActivity.this, new Observer<List<Fertilizer>>() {
                                @Override
                                public void onChanged(List<Fertilizer> fertilizers) {
                                    fertilizerProgram = fertilizers;

                                    for (int i = 0; i < fertilizerProgram.size(); i++) {
                                        Toast.makeText(IrrigationTimeActivity.this, "" + fertilizerProgram.get(i).getName(), Toast.LENGTH_SHORT).show();
                                        tvFertilizerType.append(" : " + fertilizerProgram.get(i).getName() + "\n      ");
                                        tvFertilizerTypeQuantity.append(" : " + fertilizerProgram.get(i).getQuantity() + "\n      ");
                                    }
                                }
                            });

                            btn_ok.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                }
                            });

                        }
                        @Override
                        public void onEdit(int position) {
                            Intent intent = new Intent(getBaseContext(), AddIrrigationProgramActivity.class);
                            intent.putExtra("source", "edit");
                            intent.putExtra("program",programList.get(position));
                          //  intent.putExtra("programId",programList.get(position).getProgramId());
                            startActivity(intent);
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
                Intent intent = new Intent(getBaseContext(), AddIrrigationProgramActivity.class);
                intent.putExtra("source","add");
                startActivity(intent);
            }
        });
    }
}