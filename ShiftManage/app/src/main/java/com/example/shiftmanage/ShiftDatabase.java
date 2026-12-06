package com.example.shiftmanage;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Primary Developer(s): Kyle Moreira
 * Purpose: Room database configuration that holds the shift_table.
 * Provides an ExecutorService for running background operations.
 */
@Database(entities = {Shift.class}, version = 1, exportSchema = false)
public abstract class ShiftDatabase extends RoomDatabase {
    public abstract ShiftDao shiftDao();
    private static volatile ShiftDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    // background threads for inserts, updates and deletes so the ui doesnt freeze
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    /**
     * Gets the singleton instance of the ShiftDatabase.
     * Instantiates the database on the first call in a thread-safe manner.
     * @param context the application context
     * @return the database instance
     */
    static ShiftDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (ShiftDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    ShiftDatabase.class, "shift_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}