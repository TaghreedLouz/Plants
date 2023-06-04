package com.ucasti.plants.Utilities;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.ucasti.plants.Database.ProgramViewModel;

public class BaseFragment extends Fragment {
    public ProgramViewModel model;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        model = new ViewModelProvider(BaseFragment.this)
                .get(ProgramViewModel.class);
        return super.onCreateView(inflater, container, savedInstanceState);
    }
}
