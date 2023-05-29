package com.ucasti.plants.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.Listeneres.ProgramListener;
import com.ucasti.plants.databinding.ItemFertilizerBinding;
import com.ucasti.plants.databinding.ItemFertilizerMeasurementsBinding;

import java.util.List;

public class MeasurementsAdapter extends RecyclerView.Adapter<MeasurementsAdapter.MeasurementsHolder> {



    @NonNull
    @Override
    public MeasurementsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFertilizerMeasurementsBinding binding = ItemFertilizerMeasurementsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MeasurementsAdapter.MeasurementsHolder(binding);
    }
    @Override
    public void onBindViewHolder(@NonNull MeasurementsHolder holder, int position) {

        int pos = position;


    }

    @Override
    public int getItemCount() {
        return 0;
    }

    class MeasurementsHolder extends RecyclerView.ViewHolder {
        TextView name, value;

        public MeasurementsHolder(@NonNull ItemFertilizerMeasurementsBinding binding) {
            super(binding.getRoot());
            name = binding.tvFertilizerPump;
            value = binding.tvFertilizerPumpValue;
        }
    }
}
