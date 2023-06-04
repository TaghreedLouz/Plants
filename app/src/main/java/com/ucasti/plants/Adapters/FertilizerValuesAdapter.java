package com.ucasti.plants.Adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.databinding.ItemFertilizerMeasurementsBinding;

import java.util.List;

public class FertilizerValuesAdapter extends RecyclerView.Adapter<FertilizerValuesAdapter.MeasurementsHolder> {

    List<Fertilizer> fertilizerValuesList;

    public FertilizerValuesAdapter(List<Fertilizer> fertilizerValuesList) {
        this.fertilizerValuesList = fertilizerValuesList;
    }

    @NonNull
    @Override
    public MeasurementsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFertilizerMeasurementsBinding binding = ItemFertilizerMeasurementsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new FertilizerValuesAdapter.MeasurementsHolder(binding);
    }
    @Override
    public void onBindViewHolder(@NonNull MeasurementsHolder holder, int position) {

        int pos = position;
        if (fertilizerValuesList.size() != 0 && fertilizerValuesList != null) {

            holder.name.setText(fertilizerValuesList.get(pos).getName());
            holder.value.setText(fertilizerValuesList.get(pos).getQuantity());

        }
    }

    @Override
    public int getItemCount() {
        return fertilizerValuesList.size();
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
