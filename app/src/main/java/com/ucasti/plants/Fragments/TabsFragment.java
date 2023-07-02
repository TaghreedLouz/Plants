package com.ucasti.plants.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.ucasti.plants.R;
import com.ucasti.plants.databinding.FragmentTabsBinding;


public class TabsFragment extends Fragment {
    private static final String ARG_PARAM1 = "param1";
    private String mParam1;

    public TabsFragment() {
        // Required empty public constructor
    }

    public static TabsFragment newInstance(String param1) {
        TabsFragment fragment = new TabsFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentTabsBinding binding = FragmentTabsBinding.inflate(inflater, container, false);
        if (mParam1.equals("automatic")) {
            binding.swAriValve.setEnabled(false);
            binding.swFertiPump.setEnabled(false);
            binding.swMainPump.setEnabled(false);
            binding.swFertilizer1.setEnabled(false);
            binding.swFertilizer2.setEnabled(false);
            binding.swFertilizer3.setEnabled(false);
        }
        return binding.getRoot();
    }
}