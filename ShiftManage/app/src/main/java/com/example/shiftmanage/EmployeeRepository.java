/* Primary developers: Leo Dang, Quang Duong.
 * Purpose: Read and write employee records in SQLite. */
package com.example.shiftmanage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
    private final EmployeeDatabaseHelper dbHelper;
    private static EmployeeRepository instance;

    private EmployeeRepository(Context context) {
        dbHelper = new EmployeeDatabaseHelper(context.getApplicationContext());
    }

    public static synchronized EmployeeRepository getInstance(Context context) {
        if (instance == null) {
            instance = new EmployeeRepository(context);
        }
        return instance;
    }

    /** Update a positive employee ID or insert a new row. Updates return the supplied ID; inserts return the SQLite row ID or -1 on failure. */
    public long save(Employee emp) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(EmployeeDatabaseHelper.COLUMN_NAME, emp.getName());
        values.put(EmployeeDatabaseHelper.COLUMN_ROLE, emp.getRole());
        values.put(EmployeeDatabaseHelper.COLUMN_CONTACT, emp.getContactInfo());
        values.put(EmployeeDatabaseHelper.COLUMN_ACTIVE, emp.isActive() ? 1 : 0);

        if (emp.getId() > 0) {
            db.update(EmployeeDatabaseHelper.TABLE_EMPLOYEES, values,
                    EmployeeDatabaseHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(emp.getId())});
            return emp.getId();
        } else {
            return db.insert(EmployeeDatabaseHelper.TABLE_EMPLOYEES, null, values);
        }
    }
    /** Remove the employee with this SQLite row ID and report whether a row was deleted. */
    public boolean delete(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        return db.delete(
                EmployeeDatabaseHelper.TABLE_EMPLOYEES,
                EmployeeDatabaseHelper.COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}
        ) > 0;
    }
    public List<Employee> getAll() {
        List<Employee> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(EmployeeDatabaseHelper.TABLE_EMPLOYEES, null, null, null, null, null, EmployeeDatabaseHelper.COLUMN_NAME + " ASC");
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    list.add(cursorToEmployee(cursor));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        return list;
    }

    public Employee getById(long id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(EmployeeDatabaseHelper.TABLE_EMPLOYEES, null,
                EmployeeDatabaseHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
        Employee emp = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                emp = cursorToEmployee(cursor);
            }
            cursor.close();
        }
        return emp;
    }

    /** Read the current cursor row, converting the stored integer status to a boolean. */
    private Employee cursorToEmployee(Cursor cursor) {
        Employee emp = new Employee();
        emp.setId(cursor.getLong(cursor.getColumnIndexOrThrow(EmployeeDatabaseHelper.COLUMN_ID)));
        emp.setName(cursor.getString(cursor.getColumnIndexOrThrow(EmployeeDatabaseHelper.COLUMN_NAME)));
        emp.setRole(cursor.getString(cursor.getColumnIndexOrThrow(EmployeeDatabaseHelper.COLUMN_ROLE)));
        emp.setContactInfo(cursor.getString(cursor.getColumnIndexOrThrow(EmployeeDatabaseHelper.COLUMN_CONTACT)));
        emp.setActive(cursor.getInt(cursor.getColumnIndexOrThrow(EmployeeDatabaseHelper.COLUMN_ACTIVE)) == 1);
        return emp;
    }
}