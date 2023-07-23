package com.ucasti.plants.Adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.databinding.ItemFertilizerMeasurementsBinding;

import java.util.List;

public class FlowRateFertilizerAdapter extends RecyclerView.Adapter<FlowRateFertilizerAdapter.MeasurementsHolder> {

    List<Fertilizer> flowRateQuantityList;

    public FlowRateFertilizerAdapter(List<Fertilizer> flowRateQuantityList) {
        this.flowRateQuantityList = flowRateQuantityList;
    }


    @NonNull
    @Override
    public MeasurementsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFertilizerMeasurementsBinding binding = ItemFertilizerMeasurementsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new FlowRateFertilizerAdapter.MeasurementsHolder(binding);
    }
    @Override
    public void onBindViewHolder(@NonNull MeasurementsHolder holder, int position) {

        int pos = position;
        if (flowRateQuantityList.size() != 0 && flowRateQuantityList != null) {

            holder.name.setText(flowRateQuantityList.get(pos).getName());
            //holder.value.setText(flowRateQuantityList.get(pos).getQuantity()+" l/m");
            holder.liter.setText(flowRateQuantityList.get(pos).getQuantity()+" L");


        }

    }

    @Override
    public int getItemCount() {
        return flowRateQuantityList.size();
    }

    class MeasurementsHolder extends RecyclerView.ViewHolder {
        TextView name, value, liter;

        public MeasurementsHolder(@NonNull ItemFertilizerMeasurementsBinding binding) {
            super(binding.getRoot());
            name = binding.tvFertilizerPump;
//            value = binding.tvFertilizerPumpValue;
            liter = binding.tvFertilizerPumpLiter;
        }
    }
}
