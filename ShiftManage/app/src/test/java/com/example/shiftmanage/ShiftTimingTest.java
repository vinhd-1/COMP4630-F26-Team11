package com.example.shiftmanage;

import org.junit.Test;
import java.util.Calendar;
import static org.junit.Assert.*;

/** Alexi Montesinos: boundaries that determine whether deactivation is allowed. */
public class ShiftTimingTest {
    @Test public void blocksFutureAndOngoingButNotEndedShifts() {
        Calendar now = Calendar.getInstance();
        now.set(2026, Calendar.DECEMBER, 6, 12, 0, 0);
        Shift shift = new Shift();
        shift.date = "2026-12-06";
        shift.startTime = "09:00";
        shift.endTime = "13:00";
        assertTrue(shift.isUpcomingOrOngoing(now));
        shift.startTime = "14:00";
        shift.endTime = "15:00";
        assertTrue(shift.isUpcomingOrOngoing(now));
        shift.startTime = "09:00";
        shift.endTime = "12:00";
        assertFalse(shift.isUpcomingOrOngoing(now));
        shift.endTime = "11:59";
        assertFalse(shift.isUpcomingOrOngoing(now));
        shift.date = "2026-12-07";
        assertTrue(shift.isUpcomingOrOngoing(now));
        shift.date = "2026-12-05";
        shift.endTime = "23:30";
        assertFalse(shift.isUpcomingOrOngoing(now));
    }
}
