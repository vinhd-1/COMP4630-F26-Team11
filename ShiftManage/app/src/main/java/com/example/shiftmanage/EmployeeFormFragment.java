package com.example.shiftmanage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.appcompat.app.AppCompatActivity;

import com.example.shiftmanage.databinding.FragmentEmployeeFormBinding;

public class EmployeeFormFragment extends Fragment {

    private FragmentEmployeeFormBinding binding;
    private EmployeeRepository repository;
    private long employeeId = -1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentEmployeeFormBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = EmployeeRepository.getInstance(requireContext());

        if (getArguments() != null) {
            employeeId = getArguments().getLong("employeeId", -1);
        }

        if (employeeId != -1) {
            if (requireActivity() instanceof AppCompatActivity && ((AppCompatActivity) requireActivity()).getSupportActionBar() != null) {
                ((AppCompatActivity) requireActivity()).getSupportActionBar().setTitle(R.string.title_edit_employee);
            }
            if (savedInstanceState == null) {
                Employee employee = repository.getById(employeeId);
                if (employee != null) {
                    binding.editName.setText(employee.getName());
                    binding.editRole.setText(employee.getRole());
                    binding.editContact.setText(employee.getContactInfo());
                    binding.switchActive.setChecked(employee.isActive());
                }
            }
        }

        binding.buttonSave.setOnClickListener(v -> saveEmployee());
    }

    private void saveEmployee() {
        String name = binding.editName.getText() != null ? binding.editName.getText().toString().trim() : "";
        String role = binding.editRole.getText() != null ? binding.editRole.getText().toString().trim() : "";
        String contact = binding.editContact.getText() != null ? binding.editContact.getText().toString().trim() : "";
        boolean isActive = binding.switchActive.isChecked();

        boolean isValid = true;
        if (TextUtils.isEmpty(name)) {
            binding.layoutName.setError(getString(R.string.error_required));
            isValid = false;
        } else {
            binding.layoutName.setError(null);
        }

        if (TextUtils.isEmpty(role)) {
            binding.layoutRole.setError(getString(R.string.error_required));
            isValid = false;
        } else {
            binding.layoutRole.setError(null);
        }

        if (isValid) {
            Employee employee = new Employee(employeeId, name, role, contact, isActive);
            repository.save(employee);
            Navigation.findNavController(binding.getRoot()).navigateUp();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}