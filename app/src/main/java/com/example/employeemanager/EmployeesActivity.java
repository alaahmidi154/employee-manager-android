package com.example.employeemanager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Locale;

public class EmployeesActivity extends AppCompatActivity
        implements EmployeeAdapter.OnEmployeeActionListener {

    private ArrayList<Employee> employees;
    private final ArrayList<Employee> displayed = new ArrayList<>();
    private EmployeeAdapter adapter;

    private TextView tvCount, tvEmpty, tvListTitle;
    private LinearLayout chipContainer;
    private EditText etSearch;

    private static final String FILTER_ABSENT = "__absents__";
    private String selectedFilter = null;
    private String query = "";

    private final ActivityResultLauncher<Intent> addLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Employee newEmployee = EmployeeData.getEmployee(result.getData());
                    newEmployee.setId(EmployeeData.saveNew(newEmployee));

                    employees.add(newEmployee);
                    refreshList();
                    Toast.makeText(this, R.string.toast_added, Toast.LENGTH_SHORT).show();
                }
            });

    private final ActivityResultLauncher<Intent> editLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Employee updated = EmployeeData.getEmployee(result.getData());
                    Employee old = EmployeeData.findById(updated.getId());
                    if (old == null) return;

                    employees.set(employees.indexOf(old), updated);
                    EmployeeData.saveUpdate(updated);
                    refreshList();
                    Toast.makeText(this, R.string.toast_updated, Toast.LENGTH_SHORT).show();
                }
            });

    private final ActivityResultLauncher<Intent> detailsLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() != RESULT_OK || result.getData() == null) return;

                Intent data = result.getData();
                Employee employee = EmployeeData.findById(data.getIntExtra(EmployeeData.EXTRA_ID, -1));
                if (employee == null) return;

                String action = data.getStringExtra(EmployeeData.EXTRA_ACTION);
                if (EmployeeData.ACTION_EDIT.equals(action)) {
                    openEdit(employee);
                } else if (EmployeeData.ACTION_DELETE.equals(action)) {
                    confirmDelete(employee);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employees);

        EmployeeData.init(this);
        employees = EmployeeData.getEmployees();

        tvCount = findViewById(R.id.tvCount);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvListTitle = findViewById(R.id.tvListTitle);
        chipContainer = findViewById(R.id.chipContainer);
        etSearch = findViewById(R.id.etSearch);
        ListView lvEmployees = findViewById(R.id.lvEmployees);


        adapter = new EmployeeAdapter(this, displayed, this);
        lvEmployees.setAdapter(adapter);

        lvEmployees.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, EmployeeDetailsActivity.class);
            EmployeeData.putEmployee(intent, displayed.get(position));
            detailsLauncher.launch(intent);
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { }
            @Override public void afterTextChanged(Editable s) {
                query = s.toString().trim().toLowerCase(Locale.ROOT);
                refreshList();
            }
        });

        Intent intent = getIntent();
        selectedFilter = intent.getStringExtra(EmployeeData.EXTRA_FILTER_DEPARTMENT);
        if (intent.getBooleanExtra(EmployeeData.EXTRA_FILTER_ABSENT, false)) {
            selectedFilter = FILTER_ABSENT;
        }
        buildFilterChips();

        if (savedInstanceState == null && intent.getBooleanExtra(EmployeeData.EXTRA_FOCUS_SEARCH, false)) {
            etSearch.requestFocus();
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        BottomNav.highlight(this, BottomNav.EMPLOYEES);
        BottomNav.setupClicks(this, BottomNav.EMPLOYEES);
        findViewById(R.id.navAdd).setOnClickListener(v -> openAdd());
        findViewById(R.id.navAbsents).setOnClickListener(v -> {
            selectedFilter = FILTER_ABSENT;
            buildFilterChips();
            refreshList();
        });

        refreshList();

        if (savedInstanceState == null && intent.getBooleanExtra(EmployeeData.EXTRA_OPEN_ADD, false)) {
            openAdd();
        }
    }

    private void openAdd() {
        addLauncher.launch(new Intent(this, AddEmployeeActivity.class));
    }
    private void openEdit(Employee employee) {
        Intent intent = new Intent(this, EditEmployeeActivity.class);
        EmployeeData.putEmployee(intent, employee);
        editLauncher.launch(intent);
    }

    private void confirmDelete(Employee employee) {
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(R.string.delete_title)
                .setMessage(getString(R.string.delete_message, employee.getNomComplet()))
                .setPositiveButton(R.string.delete, (d, which) -> {
                    employees.remove(employee);
                    EmployeeData.saveDelete(employee);
                    refreshList();
                    Toast.makeText(this, R.string.toast_deleted, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(getColor(R.color.red));
    }

    @Override
    public void onEditClicked(Employee employee) {
        openEdit(employee);
    }
    @Override
    public void onDeleteClicked(Employee employee) {
        confirmDelete(employee);
    }

    private void refreshList() {
        displayed.clear();
        for (Employee e : employees) {
            boolean filterOk = selectedFilter == null
                    || (selectedFilter.equals(FILTER_ABSENT) ? e.isAbsent()
                                                             : e.getDepartement().equals(selectedFilter));
            boolean searchOk = query.isEmpty()
                    || e.getNomComplet().toLowerCase(Locale.ROOT).contains(query)
                    || e.getPoste().toLowerCase(Locale.ROOT).contains(query)
                    || e.getDepartement().toLowerCase(Locale.ROOT).contains(query)
                    || e.getTelephone().replace(" ", "").contains(query.replace(" ", ""));
            if (filterOk && searchOk) displayed.add(e);
        }
        adapter.notifyDataSetChanged();

        if (selectedFilter == null) tvListTitle.setText(R.string.filter_all);
        else if (selectedFilter.equals(FILTER_ABSENT)) tvListTitle.setText(R.string.action_absents);
        else tvListTitle.setText(selectedFilter);
        tvCount.setText(getString(R.string.employee_count, displayed.size()));
        tvEmpty.setVisibility(displayed.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void buildFilterChips() {
        chipContainer.removeAllViews();
        addChip(getString(R.string.filter_all), null);
        addChip(getString(R.string.action_absents), FILTER_ABSENT);
        for (String dept : getResources().getStringArray(R.array.departments)) {
            addChip(dept, dept);
        }
    }

    private void addChip(String label, String filter) {
        TextView chip = new TextView(this);
        chip.setText(label);
        chip.setTextSize(13);
        int padH = BottomNav.dp(this, 16), padV = BottomNav.dp(this, 9);
        chip.setPadding(padH, padV, padH, padV);

        boolean selected = (filter == null && selectedFilter == null)
                || (filter != null && filter.equals(selectedFilter));
        chip.setBackgroundResource(selected ? R.drawable.bg_chip_selected : R.drawable.bg_chip);
        chip.setTextColor(getColor(selected ? R.color.on_accent : R.color.ink));

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMarginEnd(BottomNav.dp(this, 8));
        chip.setLayoutParams(lp);

        chip.setOnClickListener(v -> {
            selectedFilter = filter;
            buildFilterChips();
            refreshList();
        });
        chipContainer.addView(chip);
    }
}
