/* Primary developers: Kyle Moreira.
 * Purpose: Create, edit and delete shifts using the active employee roster. */
package com.example.shiftmanage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.navigation.Navigation;
import com.example.shiftmanage.databinding.FragmentShiftFormBinding;
import java.util.ArrayList;
import java.util.List;

public class ShiftFormFragment extends Fragment {
    //fragment initialization params
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private String mParam1;
    private String mParam2;
    private FragmentShiftFormBinding bind;
    private ShiftRepository shiftRepo;
    private EmployeeRepository empRepo;
    // only the active employees, the employee dropdown lists these after the pick prompt
    private List<Employee> active = new ArrayList<>();
    // every half hour of the day as HH:mm, the time dropdowns list these after the pick prompt
    private List<String> times = new ArrayList<>();
    //-1 means its a new shift, anything else is the id of the one being edited
    private long shiftId = -1;
    // so a shift being edited only gets put in the form once
    private boolean loaded = false;

    public ShiftFormFragment() {
        // Required empty public constructor
    }
    public static ShiftFormFragment newInstance(String param1, String param2) {
        ShiftFormFragment fragment = new ShiftFormFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        bind = FragmentShiftFormBinding.inflate(inflater, container, false);
        return bind.getRoot();
    }

    /** Build the active-employee and half-hour choices. On first entry, seed a new date or observe the shift identified by shiftId. */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        shiftRepo = new ShiftRepository(requireContext());
        empRepo = EmployeeRepository.getInstance(requireContext());

        // shiftId comes from edit on the schedule screen, date comes from add
        String date = "";
        if (getArguments() != null) {
            ShiftFormFragmentArgs args = ShiftFormFragmentArgs.fromBundle(getArguments());
            shiftId = args.getShiftId();
            date = args.getDate();
        }

        // goes through every employee and only keeps the active ones
        // spot 0 in the dropdown is the pick prompt so nobody is picked to start
        active = new ArrayList<>();
        List<String> empNames = new ArrayList<>();
        empNames.add(getString(R.string.p_emp));
        for (Employee e : empRepo.getAll()) {
            if (e.isActive()) {
                active.add(e);
                empNames.add(getString(R.string.s_emp_role, e.getName(), e.getRole()));
            }
        }
        ArrayAdapter<String> empAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, empNames);
        empAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        bind.spEmp.setAdapter(empAdapter);

        // makes every half hour from 12:00 AM to 11:30 PM, 48 total
        // times keeps them as HH:mm for saving, timeNames is what shows in the dropdowns
        times = new ArrayList<>();
        List<String> timeNames = new ArrayList<>();
        timeNames.add(getString(R.string.p_time));
        for (int h = 0; h < 24; h++) {
            for (int m = 0; m < 60; m += 30) {
                times.add(Shift.toTime(h, m));
                timeNames.add(Shift.showTime(Shift.toTime(h, m)));
            }
        }
        ArrayAdapter<String> startAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, timeNames);
        startAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        bind.spStart.setAdapter(startAdapter);
        ArrayAdapter<String> endAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, timeNames);
        endAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        bind.spEnd.setAdapter(endAdapter);

        // new shift, start w the date from the schedule screen
        // only the first time, after rotating the box already has whatever was typed
        if (shiftId == -1 && savedInstanceState == null) {
            bind.eDate.setText(date);
        }

        // editing gets the Edit Shift title and the delete button
        // first time only, wait for room to send the saved shift back then put it in the form
        if (shiftId != -1) {
            if (((AppCompatActivity) requireActivity()).getSupportActionBar() != null) {
                ((AppCompatActivity) requireActivity()).getSupportActionBar().setTitle(R.string.l_edit_shift);
            }
            bind.bDel.setVisibility(View.VISIBLE);
            if (savedInstanceState == null) {
                shiftRepo.getShiftById(shiftId).observe(getViewLifecycleOwner(), new Observer<Shift>() {
                    @Override
                    public void onChanged(Shift s) {
                        if (s != null && !loaded) {
                            loaded = true;
                            fillForm(s);
                        }
                    }
                });
            }
        }

        bind.bSave.setOnClickListener(clickedView -> save());
        bind.bDel.setOnClickListener(clickedView -> delete());
    }

    // puts a saved shift in the form, finds its spot in each dropdown
    // +1 everywhere cause spot 0 is the pick prompt
    // if the employee isnt active anymore theyre not in the list so it stays on the prompt
    private void fillForm(Shift s) {
        for (int i = 0; i < active.size(); i++) {
            if (active.get(i).getId() == s.employeeId) {
                bind.spEmp.setSelection(i + 1);
            }
        }
        bind.eDate.setText(s.date);
        bind.spStart.setSelection(times.indexOf(s.startTime) + 1);
        bind.spEnd.setSelection(times.indexOf(s.endTime) + 1);
    }

    // checks every field and adds a msg to errs for each problem
    // employee, date, start and end all have to be picked, and end has to be after start
    private void save() {
        Log.d("--DEBUG--", "SAVE BUTTON");
        int empPos = bind.spEmp.getSelectedItemPosition();
        int startPos = bind.spStart.getSelectedItemPosition();
        int endPos = bind.spEnd.getSelectedItemPosition();
        String date = bind.eDate.getText().toString().trim();

        List<String> errs = new ArrayList<>();
        if (empPos <= 0) {
            errs.add(getString(R.string.err_emp));
        }
        if (date.isEmpty()) {
            errs.add(getString(R.string.err_date));
        } else if (!Shift.isDate(date)) {
            errs.add(getString(R.string.err_date_bad));
        }
        if (startPos <= 0) {
            errs.add(getString(R.string.err_start));
        }
        if (endPos <= 0) {
            errs.add(getString(R.string.err_end));
        }

        Shift s = new Shift();
        if (shiftId != -1) {
            s.id = shiftId;
        }
        s.date = date;
        if (empPos > 0) {
            s.employeeId = active.get(empPos - 1).getId();
        }
        if (startPos > 0 && endPos > 0) {
            s.startTime = times.get(startPos - 1);
            s.endTime = times.get(endPos - 1);
            if (!s.endsAfterStart()) {
                errs.add(getString(R.string.err_order));
            }
        }

        // any problems, show them all in red one per line and dont save
        if (!errs.isEmpty()) {
            String msg = "";
            for (String err : errs) {
                msg += err + "\n";
            }
            Log.d("--DEBUG--", "NOT SAVED: " + errs);
            bind.tErr.setText(msg.trim());
            bind.tErr.setVisibility(View.VISIBLE);
            return;
        }

        // all good, save it and go back to the schedule
        Log.d("--DEBUG--", "SAVED SHIFT: " + s.employeeId + " " + s.date + " " + s.startTime + "-" + s.endTime);
        shiftRepo.save(s);
        Navigation.findNavController(bind.getRoot()).navigateUp();
    }

    // only shows when editing, deletes this shift and goes back to the schedule
    // room only needs the id to delete it
    private void delete() {
        Log.d("--DEBUG--", "DELETE BUTTON: " + shiftId);
        Shift s = new Shift();
        s.id = shiftId;
        shiftRepo.delete(s);
        Toast.makeText(requireContext(), R.string.del_done, Toast.LENGTH_SHORT).show();
        Navigation.findNavController(bind.getRoot()).navigateUp();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        bind = null;
    }
}