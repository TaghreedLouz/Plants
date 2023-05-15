package com.ucasti.plants.Utilities;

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

    void insertProgram(Program program) {
        repository.insertProgram(program);
    }

    void updateProgram(Program program) {
        repository.updateProgram(program);
    }

    void deleteProgram(Program program) {
        repository.deleteProgram(program);
    }

    LiveData<List<Program>> getAllProgram() {
        return repository.getAllProgram();

    }
}
