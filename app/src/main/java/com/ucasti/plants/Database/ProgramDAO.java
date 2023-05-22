package com.ucasti.plants.Database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ProgramDAO {
    @Insert
    long insertProgram(Program program);

    @Update
    void updateProgram(Program program);
    @Delete
    void deleteProgram(Program program);

    @Query("select * from program")
    LiveData<List<Program>> getAllProgram();

}
