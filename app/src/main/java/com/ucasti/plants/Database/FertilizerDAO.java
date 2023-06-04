package com.ucasti.plants.Database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Ignore;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface FertilizerDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertFertilizer(Fertilizer... fertilizer);

    @Update
    void updateFertilizer(Fertilizer fertilizer);

    @Delete
    void deleteFertilizer(Fertilizer... fertilizer);

    @Query("select * from fertilizer where programID =:programID order by id")
    LiveData<List<Fertilizer>> getAllFertilizerByProgramID(long programID);

    @Query("delete from fertilizer where programID =:programID")
    void deleteAllFertilizerByProgramId(long programID);

}
