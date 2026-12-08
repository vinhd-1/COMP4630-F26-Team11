/* Primary developers: Kyle Moreira.
 * Purpose: Expose observable shift queries and dispatch writes to the database executor. */
package com.example.shiftmanage;

import android.content.Context;
import androidx.lifecycle.LiveData;
import java.util.List;

// shift repo, goes between the screens and the shift db
// gets hand back LiveData, saves and deletes run on the db background threads
public class ShiftRepository {
    private final ShiftDao shiftDao;
    public ShiftRepository(Context context) {
        ShiftDatabase db = ShiftDatabase.getDatabase(context);
        shiftDao = db.shiftDao();
    }
    public LiveData<List<Shift>> getAll() {
        return shiftDao.getAll();
    }


    public LiveData<Shift> getShiftById(Long shiftId) {
        return shiftDao.getShiftById(shiftId);
    }

    public LiveData<List<Shift>> getByDate(String date) {
        return shiftDao.getByDate(date);
    }

    public LiveData<List<Shift>> getByEmployee(long empId) {
        return shiftDao.getByEmployee(empId);
    }

    // no id yet means its new so insert it, otherwise update the row w that id
    public void save(Shift shift) {
        ShiftDatabase.databaseWriteExecutor.execute(() -> {
            if (shift.id == null) {
                shiftDao.insert(shift);
            } else {
                shiftDao.update(shift);
            }
        });
    }

    public void delete(Shift shift) {
        ShiftDatabase.databaseWriteExecutor.execute(() -> {
            shiftDao.delete(shift);
        });
    }
}
