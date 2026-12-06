package com.example.shiftmanage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import java.util.Calendar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.shiftmanage.databinding.FragmentDashboardBinding;

/**
 * Primary Developer(s): Leo Dang, Alexi Montesinos
 * Purpose: Shows employee counts and today's locally stored shifts on the dashboard.
 */
public class DashboardFragment extends Fragment {
    private FragmentDashboardBinding binding;
    private EmployeeStatusViewModel statusViewModel;
    private EmployeeRepository repository;
    private List<Shift> shifts = new ArrayList<>();
    private boolean shiftsLoaded;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable refreshDate = new Runnable() {
        @Override public void run() {
            renderShifts();
            handler.postDelayed(this, 60_000);
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        shiftsLoaded = false;
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = EmployeeRepository.getInstance(requireContext());
        statusViewModel = new ViewModelProvider(requireActivity()).get(EmployeeStatusViewModel.class);
        statusViewModel.getEmployees().observe(getViewLifecycleOwner(), employees -> {
            int active = 0;
            for (Employee employee : employees) if (employee.isActive()) active++;
            binding.totalCount.setText(getString(R.string.employee_count, employees.size()));
            binding.activeCount.setText(getString(R.string.employee_count, active));
            binding.inactiveCount.setText(getString(R.string.employee_count, employees.size() - active));
            renderShifts();
        });
        new ShiftRepository(requireContext()).getAll().observe(getViewLifecycleOwner(), current -> {
            shifts = current == null ? new ArrayList<>() : current;
            shiftsLoaded = true;
            renderShifts();
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        statusViewModel.refresh(repository);
        handler.removeCallbacks(refreshDate);
        handler.post(refreshDate);
    }

    /**
     * Refreshes the date and currently displayed shifts.
     * Called on return and each minute so a foreground dashboard follows midnight.
     */
    private void renderShifts() {
        if (binding == null || repository == null) return;
        String today = Shift.toDate(Calendar.getInstance());
        binding.todayDate.setText(Shift.showDate(today));
        if (!shiftsLoaded) {
            binding.todayShifts.setText(R.string.loading_shifts);
            return;
        }
        StringBuilder lines = new StringBuilder();
        for (Shift shift : shifts) {
            if (!today.equals(shift.date)) continue;
            Employee employee = repository.getById(shift.employeeId);
            String name = employee == null ? getString(R.string.unknown_emp) : employee.getName();
            if (lines.length() > 0) lines.append("\n\n");
            lines.append(getString(R.string.dashboard_shift, name,
                    Shift.showTime(shift.startTime), Shift.showTime(shift.endTime)));
        }
        binding.todayShifts.setText(lines.length() == 0 ? getString(R.string.empty_dashboard) : lines.toString());
    }

    @Override
    public void onPause() {
        handler.removeCallbacks(refreshDate);
        super.onPause();
    }

    @Override
    public void onDestroyView() {
        handler.removeCallbacks(refreshDate);
        super.onDestroyView();
        binding = null;
    }
}
