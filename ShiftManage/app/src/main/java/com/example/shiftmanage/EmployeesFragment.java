package com.example.shiftmanage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.shiftmanage.databinding.FragmentEmployeesBinding;

import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import android.text.Editable;
import android.text.TextWatcher;

/* Primary developers: Leo Dang (original list), Alexi Montesinos (status filters),
 * Quang Duong (name search).
 * Purpose: display and filter employees, and navigate to the existing employee form. */
public class EmployeesFragment extends Fragment {

    private FragmentEmployeesBinding binding;
    private EmployeeAdapter adapter;
    private EmployeeRepository repository;
    private EmployeeStatusViewModel statusViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentEmployeesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = EmployeeRepository.getInstance(requireContext());
        statusViewModel = new ViewModelProvider(requireActivity()).get(EmployeeStatusViewModel.class);

        adapter = new EmployeeAdapter(employee -> {
            EmployeesFragmentDirections.ActionNavigationEmployeesToEmployeeFormFragment action = 
                EmployeesFragmentDirections.actionNavigationEmployeesToEmployeeFormFragment();
            action.setEmployeeId(employee.getId());
            Navigation.findNavController(view).navigate(action);
        });

        binding.recyclerEmployees.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerEmployees.setAdapter(adapter);
        binding.editSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {
                renderEmployees();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        statusViewModel.getEmployees().observe(getViewLifecycleOwner(), employees -> renderEmployees());
        statusViewModel.getFilter().observe(getViewLifecycleOwner(), filter -> {
            int id = R.id.filter_all;
            if (EmployeeStatusViewModel.Filter.ACTIVE.name().equals(filter)) id = R.id.filter_active;
            if (EmployeeStatusViewModel.Filter.INACTIVE.name().equals(filter)) id = R.id.filter_inactive;
            if (binding.statusFilters.getCheckedChipId() != id) binding.statusFilters.check(id);
            renderEmployees();
        });
        binding.statusFilters.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            int id = checkedIds.get(0);
            EmployeeStatusViewModel.Filter filter = EmployeeStatusViewModel.Filter.ALL;
            if (id == R.id.filter_active) filter = EmployeeStatusViewModel.Filter.ACTIVE;
            if (id == R.id.filter_inactive) filter = EmployeeStatusViewModel.Filter.INACTIVE;
            if (statusViewModel.getSelectedFilter() != filter) statusViewModel.selectFilter(filter);
        });

        binding.fabAddEmployee.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(
                EmployeesFragmentDirections.actionNavigationEmployeesToEmployeeFormFragment()
            );
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        statusViewModel.refresh(repository);
    }

    /** Apply the name query to the status-filtered employees and choose the matching empty-state message. */
    private void renderEmployees() {
        List<Employee> employees = statusViewModel.getFilteredEmployees();

        String query = binding.editSearch.getText() != null
                ? binding.editSearch.getText().toString().trim().toLowerCase(Locale.ROOT)
                : "";

        List<Employee> results = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee.getName().toLowerCase(Locale.ROOT).contains(query)) {
                results.add(employee);
            }
        }

        adapter.setEmployees(results);

        int emptyMessage = R.string.empty_employees;

        if (!query.isEmpty()) {
            emptyMessage = R.string.empty_search_employees;
        } else if (statusViewModel.getSelectedFilter() == EmployeeStatusViewModel.Filter.ACTIVE) {
            emptyMessage = R.string.empty_active_employees;
        } else if (statusViewModel.getSelectedFilter() == EmployeeStatusViewModel.Filter.INACTIVE) {
            emptyMessage = R.string.empty_inactive_employees;
        }

        binding.textEmployees.setText(emptyMessage);

        if (results.isEmpty()) {
            binding.textEmployees.setVisibility(View.VISIBLE);
            binding.recyclerEmployees.setVisibility(View.GONE);
        } else {
            binding.textEmployees.setVisibility(View.GONE);
            binding.recyclerEmployees.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding.recyclerEmployees.setAdapter(null);
        adapter = null;
        binding = null;
    }
}
