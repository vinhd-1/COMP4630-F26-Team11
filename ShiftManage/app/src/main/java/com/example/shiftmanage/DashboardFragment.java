package com.example.shiftmanage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.shiftmanage.databinding.FragmentDashboardBinding;

/* Primary developers: Leo Dang (original screen), Alexi Montesinos (employee summary).
 * Purpose: show current employee counts from the existing local repository. */
public class DashboardFragment extends Fragment {
    private FragmentDashboardBinding binding;
    private EmployeeStatusViewModel statusViewModel;
    private EmployeeRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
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
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        statusViewModel.refresh(repository);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
