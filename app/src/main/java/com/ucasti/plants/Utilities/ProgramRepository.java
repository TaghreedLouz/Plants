package com.ucasti.plants.Utilities;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

public class ProgramRepository {
    ProgramDAO programDAO;

    public ProgramRepository(Application application) {
        ProgramDatabase database = ProgramDatabase.getDatabase(application);
        programDAO = database.programDAO();
    }

    void insertProgram(Program program){
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                programDAO.insertProgram(program);
            }
        });
    }

    void updateProgram(Program program){
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                programDAO.updateProgram(program);
            }
        });
    }

    void deleteProgram(Program program){
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                programDAO.deleteProgram(program);
            }
        });
    }

    LiveData<List<Program>> getAllProgram(){
        return programDAO.getAllProgram();
    }
}
