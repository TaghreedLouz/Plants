package com.ucasti.plants.Adapters;

import android.app.Dialog;
import android.content.Context;
import android.location.LocationManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ucasti.plants.Listeneres.ProgramListener;
import com.ucasti.plants.Database.Program;
import com.ucasti.plants.databinding.ItemIrrigationProgramBinding;

import java.util.List;

public class IrrigationProgramAdapter extends RecyclerView.Adapter<IrrigationProgramAdapter.IrrigationProgramHolder> {
    List<Program> programList;
    ProgramListener listener;

    public IrrigationProgramAdapter(List<Program> programList, ProgramListener listener) {
        this.programList = programList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public IrrigationProgramHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemIrrigationProgramBinding binding = ItemIrrigationProgramBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new IrrigationProgramHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull IrrigationProgramHolder holder, int position) {
        int pos = position;
        if (programList.size() != 0 && programList != null) {
            holder.tvProgramName.setText(programList.get(pos).getName());
            holder.imgDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onDelete(pos);
                }
            });
            holder.imgInfo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onDetails(pos);
                }
            });
            holder.imgEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onEdit(pos);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return programList.size();
    }

    class IrrigationProgramHolder extends RecyclerView.ViewHolder {
        ImageView imgDelete, imgEdit, imgInfo;
        TextView tvProgramName;

        public IrrigationProgramHolder(@NonNull ItemIrrigationProgramBinding binding) {
            super(binding.getRoot());
            imgDelete = binding.imgDelete;
            imgEdit = binding.imgEdit;
            imgInfo = binding.imgInfo;
            tvProgramName = binding.tvProgramName;
        }
    }

}
