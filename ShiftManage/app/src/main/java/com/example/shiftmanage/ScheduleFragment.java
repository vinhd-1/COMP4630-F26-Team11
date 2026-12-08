/* Primary developers: Leo Dang, Kyle Moreira.
 * Purpose: Browse shifts by date and open the form for a new or selected shift. */
package com.example.shiftmanage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.shiftmanage.databinding.FragmentScheduleBinding;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.widget.ArrayAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import java.util.ArrayList;
import java.util.List;

public class ScheduleFragment extends Fragment {

    private FragmentScheduleBinding binding;
    private ScheduleViewModel scheduleViewModel;
    private ShiftRepository shiftRepo;
    private EmployeeRepository empRepo;
    // every shift room sends back, and just the ones on the picked date
    private List<Shift> allShifts = new ArrayList<>();
    private List<Shift> dayShifts = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentScheduleBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    /** Observe the selected day and Room results independently so changing either refreshes the shift list. */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        scheduleViewModel = new ViewModelProvider(requireActivity()).get(ScheduleViewModel.class);
        shiftRepo = new ShiftRepository(requireContext());
        empRepo = EmployeeRepository.getInstance(requireContext());

        // lets the shift list scroll if theres too many to fit
        binding.tShifts.setMovementMethod(new ScrollingMovementMethod());

        // arrows go back or forward a day
        binding.bPrev.setOnClickListener(clickedView -> {
            Log.d("--DEBUG--", "PREV DAY BUTTON");
            scheduleViewModel.moveDay(-1);
        });
        binding.bNext.setOnClickListener(clickedView -> {
            Log.d("--DEBUG--", "NEXT DAY BUTTON");
            scheduleViewModel.moveDay(1);
        });

        // typing a date in the box switches to it once its a full yyyy-mm-dd
        binding.eDate.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                scheduleViewModel.pickDate(s.toString().trim());
            }
        });

        // date changed, put it in the box if its not already there, then show that day
        scheduleViewModel.date.observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String newDate) {
                if (!binding.eDate.getText().toString().trim().equals(newDate)) {
                    binding.eDate.setText(newDate);
                }
                binding.tDay.setText(Shift.showDate(newDate));
                showShifts();
            }
        });


        // room sends the whole list again any time a shift gets added, edited or deleted
        shiftRepo.getAll().observe(getViewLifecycleOwner(), new Observer<List<Shift>>() {
            @Override
            public void onChanged(List<Shift> shifts) {
                allShifts = shifts;
                showShifts();
            }
        });

        // opens a blank form w the picked date already filled in
        binding.bAdd.setOnClickListener(clickedView -> {
            Log.d("--DEBUG--", "ADD SHIFT BUTTON: " + scheduleViewModel.date.getValue());
            ScheduleFragmentDirections.SToSf action = ScheduleFragmentDirections.sToSf();
            action.setDate(scheduleViewModel.date.getValue());
            Navigation.findNavController(clickedView).navigate(action);
        });

        // opens the form w whatever shift is picked in the dropdown
        binding.bEdit.setOnClickListener(clickedView -> {
            int pos = binding.spShifts.getSelectedItemPosition();
            if (pos < 0 || pos >= dayShifts.size()) {
                return;
            }
            Shift s = dayShifts.get(pos);
            Log.d("--DEBUG--", "EDIT SHIFT BUTTON: " + s.id);
            ScheduleFragmentDirections.SToSf action = ScheduleFragmentDirections.sToSf();
            action.setShiftId(s.id);
            Navigation.findNavController(clickedView).navigate(action);
        });
    }


    // gets the picked date shifts and writes them out numbered, one per line
    // the dropdown gets the same lines so the numbers match up
    // nothing that day, show the empty msg and hide the list, dropdown and edit button
    private void showShifts() {
        dayShifts = scheduleViewModel.shiftsOnDate(allShifts);
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < dayShifts.size(); i++) {
            Shift s = dayShifts.get(i);
            Employee e = empRepo.getById(s.employeeId);
            String who = getString(R.string.unknown_emp);
            if (e != null) {
                who = getString(R.string.s_emp_role, e.getName(), e.getRole());
            }
            lines.add(getString(R.string.s_line, i + 1,
                    Shift.showTime(s.startTime), Shift.showTime(s.endTime), who));
        }

        String text = "";
        for (String line : lines) {
            text += line + "\n\n";
        }
        binding.tShifts.setText(text.trim());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, lines);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spShifts.setAdapter(adapter);

        if (dayShifts.isEmpty()) {
            binding.textSchedule.setVisibility(View.VISIBLE);
            binding.tShifts.setVisibility(View.GONE);
            binding.spShifts.setVisibility(View.GONE);
            binding.bEdit.setVisibility(View.GONE);
        } else {
            binding.textSchedule.setVisibility(View.GONE);
            binding.tShifts.setVisibility(View.VISIBLE);
            binding.spShifts.setVisibility(View.VISIBLE);
            binding.bEdit.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

