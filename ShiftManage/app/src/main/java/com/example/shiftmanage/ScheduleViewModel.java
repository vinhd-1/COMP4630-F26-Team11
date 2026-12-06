/* Primary developers: Kyle Moreira.
 * Purpose: Keep the selected schedule date and filter shifts for that day. */
package com.example.shiftmanage;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

//store the picked date as yyyy-mm-dd, starts on today
// shared w the activity so the date stays when rotating, switching tabs, or going to the form and back
public class ScheduleViewModel extends ViewModel {
    final MutableLiveData<String> date = new MutableLiveData<>(Shift.toDate(Calendar.getInstance()));
    // n is -1 or 1, moves the picked date back or forward a day
    // calendar handles rolling over months and years
    public void moveDay(int n) {
        Calendar c = Shift.toCal(date.getValue());
        c.add(Calendar.DAY_OF_MONTH, n);
        date.setValue(Shift.toDate(c));
    }



    // only switches if its a real date and not the one already picked
    // so half typed dates get ignored and the text watcher doesnt loop
    public void pickDate(String d) {
        if (Shift.isDate(d) && !d.equals(date.getValue())) {
            date.setValue(d);
        }
    }

    // goes through every shift and only keeps the ones on the picked date
    // the list from room is already sorted by date then start time so these stay in order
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