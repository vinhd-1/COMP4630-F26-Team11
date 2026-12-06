package com.example.shiftmanage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

/**
 * Primary Developer(s): Quang Duong, Leo Dang
 * Purpose: Repository for handling employee data operations over a SQLite database.
 */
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

    /**
     * Saves a new employee or updates an existing one in the database.
     * @param emp The employee object to save.
     * @return The ID of the saved employee.
     */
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
    public boolean delete(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        return db.delete(
                EmployeeDatabaseHelper.TABLE_EMPLOYEES,
                EmployeeDatabaseHelper.COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}
        ) > 0;
    }
    /**
     * Retrieves all employees from the database ordered by name.
     * @return A list of all stored employees.
     */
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

    /**
     * Retrieves a specific employee by their ID.
     * @param id The ID of the employee to retrieve.
     * @return The employee object if found, or null if it does not exist.
     */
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