package com.ucasti.plants.Database;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class ProgramViewModel extends AndroidViewModel {
    ProgramRepository repository;

    public ProgramViewModel(@NonNull Application application) {
        super(application);
        repository = new ProgramRepository(application);
    }

    public long insertProgram(Program program) {
        return repository.insertProgram(program);
    }

    public void updateProgram(Program program) {
        repository.updateProgram(program);
    }

    public void deleteProgram(Program program) {
        repository.deleteProgram(program);
    }

    public LiveData<List<Program>> getAllProgram() {
        return repository.getAllProgram();
    }

    public void insertFertilizer(Fertilizer... fertilizer) {
        repository.insertFertilizer(fertilizer);
    }

    public void updateFertilizer(Fertilizer fertilizer) {
        repository.updateFertilizer(fertilizer);
    }

    public void deleteFertilizer(Fertilizer... fertilizer) {
        repository.deleteFertilizer(fertilizer);
    }

    public LiveData<List<Fertilizer>> getAllFertilizerByProgramID(long programID) {
        return repository.getAllFertilizerByProgramID(programID);
    }

    public void deleteAllFertilizerByProgramId(long programID) {
        repository.deleteAllFertilizerByProgramId(programID);
    }
}
