package com.example.shiftmanage;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;

/* Primary developer: Alexi Montesinos.
 * Purpose: share employee snapshots and retain the selected status filter.
 * Existing SQLite storage remains owned by EmployeeRepository. */
public class EmployeeStatusViewModel extends ViewModel {
    public enum Filter { ALL, ACTIVE, INACTIVE }
    private static final String FILTER_KEY = "employee_status_filter";
    private final SavedStateHandle savedState;
    private final MutableLiveData<List<Employee>> employees = new MutableLiveData<>(new ArrayList<>());

    public EmployeeStatusViewModel(SavedStateHandle savedState) {
        this.savedState = savedState;
    }

    public LiveData<List<Employee>> getEmployees() { return employees; }
    public LiveData<String> getFilter() {
        return savedState.getLiveData(FILTER_KEY, Filter.ALL.name());
    }
    public Filter getSelectedFilter() {
        String value = savedState.get(FILTER_KEY);
        return value == null ? Filter.ALL : Filter.valueOf(value);
    }
    public void selectFilter(Filter filter) { savedState.set(FILTER_KEY, filter.name()); }

    public void refresh(EmployeeRepository repository) {
        employees.setValue(repository.getAll());
    }

    /** Select employees from the current snapshot using the retained All, Active or Inactive filter. */
    public List<Employee> getFilteredEmployees() {
        List<Employee> result = new ArrayList<>();
        List<Employee> current = employees.getValue();
        if (current == null) return result;
        Filter filter = getSelectedFilter();
        for (Employee employee : current) {
            if (filter == Filter.ALL || (filter == Filter.ACTIVE && employee.isActive())
                    || (filter == Filter.INACTIVE && !employee.isActive())) {
                result.add(employee);
            }
        }
        return result;
    }
}
