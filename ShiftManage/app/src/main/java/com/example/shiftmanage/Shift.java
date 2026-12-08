/* Primary developers: Kyle Moreira, Alexi Montesinos.
 * Purpose: Represent a Room shift and compare same-day shift times in local time. */
package com.example.shiftmanage;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

// shift class, store id, employeeId, date, startTime, endTime
// room turns this into shift_table, one row per shift
// date saved as yyyy-MM-dd and times as HH:mm
@Entity(tableName = "shift_table")
public class Shift {
    // null till room gives it an id the first time its inserted
    @PrimaryKey(autoGenerate = true)
    public Long id;
    @ColumnInfo(name = "employee_id")
    public long employeeId;
    @ColumnInfo(name = "shift_date")
    public String date = "";
    @ColumnInfo(name = "start_time")
    public String startTime = "";
    @ColumnInfo(name = "end_time")
    public String endTime = "";
    // true only if end comes after start, shifts are same day only
    // comparing the strings works since hh:mm is always 2 digits each
    public boolean endsAfterStart() {
        return endTime.compareTo(startTime) > 0;
    }



    /** Alexi Montesinos: a shift blocks deactivation until its end, including future dates. */
    public boolean isUpcomingOrOngoing(Calendar now) {
        String today = toDate(now);
        return date.compareTo(today) > 0 || (date.equals(today)
                && endTime.compareTo(toTime(now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE))) > 0);
    }

    /**
     * Formats a Calendar instance into a yyyy-MM-dd string suitable for the database.
     * @param c the Calendar to format
     * @return the formatted date string
     */
    public static String toDate(Calendar c) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(c.getTime());
    }

    /**
     * Parses a yyyy-MM-dd string into a Calendar instance.
     * Falls back to the current date if parsing fails.
     * @param date the date string to parse
     * @return the corresponding Calendar instance
     */
    public static Calendar toCal(String date) {
        Calendar c = Calendar.getInstance();
        if (!isDate(date)) {
            return c;
        }
        try {
            c.setTime(new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(date));
        } catch (ParseException e) {
            return Calendar.getInstance();
        }
        return c;
    }

    /**
     * Validates that a string is a properly formatted and real yyyy-MM-dd date.
     * @param date the date string to check
     * @return true if valid, false otherwise
     */
    public static boolean isDate(String date) {
        if (date == null || !date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        f.setLenient(false);
        try {
            f.parse(date);
        } catch (ParseException e) {
            return false;
        }
        return true;
    }

    // hour and min into HH:mm, pads w 0 so 9:05 turns into 09:05
    public static String toTime(int h, int m) {
        return String.format(Locale.US, "%02d:%02d", h, m);
    }

    // yyyy-MM-dd into something readable like Sat, Dec 5, 2026
    public static String showDate(String date) {
        return new SimpleDateFormat("EEE, MMM d, yyyy", Locale.getDefault()).format(toCal(date).getTime());
    }


    // HH:mm into 12 hr time like 9:00 AM, if it cant be read just return what it got
    public static String showTime(String time) {
        try {
            return new SimpleDateFormat("h:mm a", Locale.getDefault())
                    .format(new SimpleDateFormat("HH:mm", Locale.US).parse(time));
        } catch (ParseException e) {
            return time;
        }
    }
}