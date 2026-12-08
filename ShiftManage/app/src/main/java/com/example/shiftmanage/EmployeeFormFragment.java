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
import androidx.appcompat.app.AlertDialog;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import java.util.Calendar;
import com.example.shiftmanage.databinding.FragmentEmployeeFormBinding;

/* Primary developers: Leo Dang (form), Quang Duong (removal),
 * Alexi Montesinos (linked-shift protection and deactivation checks).
 * Purpose: edit employee records while preserving scheduling constraints. */
public class EmployeeFormFragment extends Fragment {

    private FragmentEmployeeFormBinding binding;
    private EmployeeRepository repository;
    private long employeeId = -1;
    private boolean shiftsLoaded;
    private boolean hasLinkedShifts;
    private List<Shift> employeeShifts = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentEmployeeFormBinding.inflate(inflater, container, false);
        shiftsLoaded = false;
        hasLinkedShifts = false;
        employeeShifts = new ArrayList<>();
        return binding.getRoot();
    }

    /** Load existing values on first entry and observe linked shifts before enabling removal. */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = EmployeeRepository.getInstance(requireContext());

        if (getArguments() != null) {
            EmployeeFormFragmentArgs args = EmployeeFormFragmentArgs.fromBundle(getArguments());
            employeeId = args.getEmployeeId();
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
        if (employeeId != -1) {
            binding.buttonRemove.setVisibility(View.VISIBLE);
            binding.buttonRemove.setEnabled(false);
            // Check the Room shift store before allowing removal from the employee store.
            new ShiftRepository(requireContext()).getByEmployee(employeeId)
                    .observe(getViewLifecycleOwner(), shifts -> {
                        employeeShifts = shifts == null ? new ArrayList<>() : shifts;
                        shiftsLoaded = true;
                        hasLinkedShifts = shifts != null && !shifts.isEmpty();
                        binding.buttonRemove.setEnabled(true);
                    });
            binding.buttonRemove.setOnClickListener(v -> confirmRemoveEmployee());
        }
    }
    /** Check the latest observed shift state before asking for confirmation. */
    private void confirmRemoveEmployee() {
        if (!shiftsLoaded) return;
        if (hasLinkedShifts) {
            Toast.makeText(requireContext(), R.string.employee_has_shifts, Toast.LENGTH_LONG).show();
            return;
        }
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.confirm_remove_title)
                .setMessage(R.string.confirm_remove_message)
                .setNegativeButton(R.string.action_cancel, null)
                .setPositiveButton(R.string.action_remove, (dialog, which) -> {
                    removeEmployee();
                })
                .show();
    }
    /** Check the observed links again after confirmation before deleting the SQLite row. */
    private void removeEmployee() {
        if (!shiftsLoaded || hasLinkedShifts) {
            Toast.makeText(requireContext(), R.string.employee_has_shifts, Toast.LENGTH_LONG).show();
            return;
        }
        if (repository.delete(employeeId)) {
            Toast.makeText(requireContext(),
                    R.string.employee_removed,
                    Toast.LENGTH_SHORT).show();

            Navigation.findNavController(binding.getRoot()).navigateUp();
        } else {
            Toast.makeText(requireContext(),
                    R.string.error_remove_employee,
                    Toast.LENGTH_SHORT).show();
        }
    }

    /** Validate name and role. Saving an existing employee as inactive also requires loaded shift data with no ongoing or future shifts. */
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

        if (isValid && employeeId != -1 && !isActive) {
            if (!shiftsLoaded) {
                new AlertDialog.Builder(requireContext())
                        .setMessage(R.string.checking_employee_shifts)
                        .setPositiveButton(android.R.string.ok, null).show();
                return;
            }
            Calendar now = Calendar.getInstance();
            for (Shift shift : employeeShifts) {
                if (shift.isUpcomingOrOngoing(now)) {
                    new AlertDialog.Builder(requireContext())
                            .setTitle(R.string.cannot_deactivate)
                            .setMessage(getString(R.string.blocking_shift,
                                    Shift.showDate(shift.date), Shift.showTime(shift.startTime),
                                    Shift.showTime(shift.endTime)))
                            .setPositiveButton(android.R.string.ok, null).show();
                    return;
                }
            }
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