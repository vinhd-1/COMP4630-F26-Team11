package com.example.shiftmanage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.shiftmanage.databinding.FragmentEmployeesBinding;

import java.util.List;

public class EmployeesFragment extends Fragment {

    private FragmentEmployeesBinding binding;
    private EmployeeAdapter adapter;
    private EmployeeRepository repository;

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

        adapter = new EmployeeAdapter(employee -> {
            Bundle bundle = new Bundle();
            bundle.putLong("employeeId", employee.getId());
            Navigation.findNavController(view).navigate(R.id.action_navigation_employees_to_employeeFormFragment, bundle);
        });

        binding.recyclerEmployees.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerEmployees.setAdapter(adapter);

        binding.fabAddEmployee.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_navigation_employees_to_employeeFormFragment);
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        List<Employee> employees = repository.getAll();
        adapter.setEmployees(employees);
        if (employees.isEmpty()) {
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
        binding = null;
    }
}
