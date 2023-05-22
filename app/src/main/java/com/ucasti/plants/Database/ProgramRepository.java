package com.ucasti.plants.Database;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

public class ProgramRepository {
    ProgramDAO programDAO;
    FertilizerDAO fertilizerDAO;

    public ProgramRepository(Application application) {
        ProgramDatabase database = ProgramDatabase.getDatabase(application);
        programDAO = database.programDAO();
        fertilizerDAO = database.fertilizerDAO();
    }

    long insertProgram(Program program) {
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                programDAO.insertProgram(program);
            }
        });
        return program.getProgramId();
    }

    void updateProgram(Program program) {
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                programDAO.updateProgram(program);
            }
        });
    }

    void deleteProgram(Program program) {
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                programDAO.deleteProgram(program);
            }
        });
    }

    LiveData<List<Program>> getAllProgram() {
        return programDAO.getAllProgram();
    }

    void insertFertilizer(Fertilizer fertilizer) {
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                fertilizerDAO.insertFertilizer(fertilizer);
            }
        });
    }

    void updateFertilizer(Fertilizer fertilizer) {
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                fertilizerDAO.updateFertilizer(fertilizer);
            }
        });
    }

    void deleteFertilizer(Fertilizer fertilizer) {
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                fertilizerDAO.deleteFertilizer(fertilizer);
            }
        });
    }

    LiveData<List<Fertilizer>> getAllFertilizerByProgramID(int programID) {
        return fertilizerDAO.getAllFertilizerByProgramID(programID);
    }
}
