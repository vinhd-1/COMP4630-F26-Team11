package com.example.shiftmanage;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * Primary Developer(s): Kyle Moreira
 * Purpose: Manages the currently selected date and filters shifts for the schedule view.
 * Shared with the activity so the selected date survives rotation and tab switching.
 */
public class ScheduleViewModel extends ViewModel {
    final MutableLiveData<String> date = new MutableLiveData<>(Shift.toDate(Calendar.getInstance()));
    /**
     * Adjusts the currently selected date by a given number of days.
     * @param n the number of days to move (e.g., -1 for previous day, 1 for next day)
     */
    public void moveDay(int n) {
        Calendar c = Shift.toCal(date.getValue());
        c.add(Calendar.DAY_OF_MONTH, n);
        date.setValue(Shift.toDate(c));
    }



    /**
     * Updates the selected date if it is valid and different from the current date.
     * Prevents text watcher loops on partially typed dates.
     * @param d the new date string in yyyy-MM-dd format
     */
    public void pickDate(String d) {
        if (Shift.isDate(d) && !d.equals(date.getValue())) {
            date.setValue(d);
        }
    }

    /**
     * Filters a list of shifts, returning only those that occur on the currently selected date.
     * Assumes the input list is already sorted by date and start time.
     * @param all the full list of shifts to filter
     * @return a list of shifts on the selected date
     */
    public List<Shift> shiftsOnDate(List<Shift> all) {
        List<Shift> list = new ArrayList<>();
        for (Shift s : all) {
            if (s.date.equals(date.getValue())) {
                list.add(s);
            }
        }
        return list;
    }
}