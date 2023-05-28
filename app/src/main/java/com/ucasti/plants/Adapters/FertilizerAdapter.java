package com.ucasti.plants.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ucasti.plants.Listeneres.FertilizerListener;
import com.ucasti.plants.Listeneres.ProgramListener;
import com.ucasti.plants.Database.Fertilizer;
import com.ucasti.plants.databinding.ItemFertilizerBinding;

import java.util.List;

public class FertilizerAdapter extends RecyclerView.Adapter<FertilizerAdapter.FertilizerHolder> {

    List<Fertilizer> fertilizerList;
    FertilizerListener listener;

    public FertilizerAdapter(List<Fertilizer> fertilizerList, FertilizerListener listener) {
        this.fertilizerList = fertilizerList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FertilizerHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFertilizerBinding binding = ItemFertilizerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new FertilizerAdapter.FertilizerHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull FertilizerHolder holder, int position) {

        int pos = position;
        if (fertilizerList.size() != 0 && fertilizerList != null) {
            holder.tvFertilizerType.setText(fertilizerList.get(pos).getName());
            holder.tvFertilizerTypeQuantity.setText(fertilizerList.get(pos).getQuantity());
            holder.imgDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onDelete(pos);
                }
            });
        }

    }

    @Override
    public int getItemCount() {
        return fertilizerList.size();
    }

    class FertilizerHolder extends RecyclerView.ViewHolder {
        ImageView imgDelete;
        TextView tvFertilizerType, tvFertilizerTypeQuantity;

        public FertilizerHolder(@NonNull ItemFertilizerBinding binding) {
            super(binding.getRoot());
            imgDelete = binding.imgDelete;
            tvFertilizerType = binding.tvFertilizerType;
            tvFertilizerTypeQuantity = binding.tvFertilizerTypeQuantity;
        }
    }
}
