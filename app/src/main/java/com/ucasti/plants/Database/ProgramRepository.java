package com.ucasti.plants.Database;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class ProgramRepository {
    ProgramDAO programDAO;
    FertilizerDAO fertilizerDAO;

    public ProgramRepository(Application application) {
        ProgramDatabase database = ProgramDatabase.getDatabase(application);
        programDAO = database.programDAO();
        fertilizerDAO = database.fertilizerDAO();
    }

    long insertProgram(Program program) {
        Callable<Long> insertTask = new Callable<Long>() {
            @Override
            public Long call() throws Exception {
                return programDAO.insertProgram(program);
            }
        };
        Future<Long> future = ProgramDatabase.databaseWriteExecutor.submit(insertTask);

        try {
            return future.get(); // ارجاع id العنصر الذي تم تخزينه
        } catch (InterruptedException | ExecutionException e) {
            // معالجة الاستثناءات هنا
        }

        return -1; // قيمة تعبر عن حدوث خطأ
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

    void insertFertilizer(Fertilizer... fertilizer) {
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

    void deleteFertilizer(Fertilizer... fertilizer) {
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                fertilizerDAO.deleteFertilizer(fertilizer);
            }
        });
    }

    LiveData<List<Fertilizer>> getAllFertilizerByProgramID(long programID) {
        return fertilizerDAO.getAllFertilizerByProgramID(programID);
    }

    void deleteAllFertilizerByProgramId(long programID) {
        ProgramDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                fertilizerDAO.deleteAllFertilizerByProgramId(programID);
            }
        });
    }
}
