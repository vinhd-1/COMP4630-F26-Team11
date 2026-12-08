/* Primary developers: Kyle Moreira.
 * Purpose: Define Room writes and observable shift queries by date or employee. */
package com.example.shiftmanage;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

// shift dao, all the add, edit, delete and get stuff for shift_table
// the gets come back as LiveData so whatever is observing updates on its own when the table changes
@Dao
public interface ShiftDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Shift shift);
    @Update
    void update(Shift shift);
    @Delete
    void delete(Shift shift);
    @Query("SELECT * FROM shift_table WHERE id = :shiftId")
    LiveData<Shift> getShiftById(Long shiftId);
    // every shift, sorted by date then start time
    @Query("SELECT * FROM shift_table ORDER BY shift_date ASC, start_time ASC")
    LiveData<List<Shift>> getAll();


    // shifts on one date, earliest start first, for the dashboard today list
    @Query("SELECT * FROM shift_table WHERE shift_date = :date ORDER BY start_time ASC")
    LiveData<List<Shift>> getByDate(String date);

    // shifts for one employee, for blocking deactivate and remove
    @Query("SELECT * FROM shift_table WHERE employee_id = :empId ORDER BY shift_date ASC, start_time ASC")
    LiveData<List<Shift>> getByEmployee(long empId);
}