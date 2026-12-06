package com.example.shiftmanage;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shiftmanage.databinding.ItemEmployeeBinding;

import java.util.ArrayList;
import java.util.List;

/**
 * Primary Developer(s): Leo Dang
 * Purpose: RecyclerView adapter for displaying a list of Employee items.
 */
public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.EmployeeViewHolder> {

    private List<Employee> employeeList = new ArrayList<>();
    private final OnEmployeeClickListener listener;

    public interface OnEmployeeClickListener {
        void onEmployeeClick(Employee employee);
    }

    public EmployeeAdapter(OnEmployeeClickListener listener) {
        this.listener = listener;
    }

    /**
     * Updates the current list of employees and notifies the adapter to refresh the view.
     * @param employees the new list of employees to display
     */
    public void setEmployees(List<Employee> employees) {
        this.employeeList = employees;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public EmployeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEmployeeBinding binding = ItemEmployeeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new EmployeeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull EmployeeViewHolder holder, int position) {
        Employee employee = employeeList.get(position);
        holder.bind(employee, listener);
    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }

    static class EmployeeViewHolder extends RecyclerView.ViewHolder {
        private final ItemEmployeeBinding binding;

        public EmployeeViewHolder(ItemEmployeeBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Employee employee, OnEmployeeClickListener listener) {
            binding.textEmployeeName.setText(employee.getName());
            binding.textEmployeeRole.setText(employee.getRole());
            binding.textEmployeeStatus.setText(employee.isActive() ? "Active" : "Inactive");
            binding.getRoot().setOnClickListener(v -> listener.onEmployeeClick(employee));
        }
    }
}