package com.ucasti.plants.Database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Program.class,Fertilizer.class}, version = 1, exportSchema = false)
public abstract class ProgramDatabase extends RoomDatabase {

    public abstract ProgramDAO programDAO();
    public abstract FertilizerDAO fertilizerDAO();

    private static volatile ProgramDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static ProgramDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (ProgramDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    ProgramDatabase.class, "program_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
