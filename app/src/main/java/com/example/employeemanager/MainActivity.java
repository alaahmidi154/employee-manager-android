package com.example.employeemanager;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvTotal, tvDepartments, tvAbsences, tvPresenceRate, tvPresenceDetail;
    private ProgressBar progressPresence;
    private LinearLayout deptBreakdown;
    private String[] departments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EmployeeData.init(this);

        tvTotal = findViewById(R.id.tvTotal);
        tvDepartments = findViewById(R.id.tvDepartments);
        tvAbsences = findViewById(R.id.tvAbsences);
        tvPresenceRate = findViewById(R.id.tvPresenceRate);
        tvPresenceDetail = findViewById(R.id.tvPresenceDetail);
        progressPresence = findViewById(R.id.progressPresence);
        deptBreakdown = findViewById(R.id.deptBreakdown);
        departments = getResources().getStringArray(R.array.departments);

        String today = new SimpleDateFormat("EEEE d MMMM yyyy", Locale.FRANCE).format(new Date());
        ((TextView) findViewById(R.id.tvDate)).setText(
                today.substring(0, 1).toUpperCase(Locale.FRANCE) + today.substring(1));

        findViewById(R.id.searchBar).setOnClickListener(v ->
                BottomNav.openList(this, EmployeeData.EXTRA_FOCUS_SEARCH));

        findViewById(R.id.actionAdd).setOnClickListener(v ->
                BottomNav.openList(this, EmployeeData.EXTRA_OPEN_ADD));
        findViewById(R.id.actionList).setOnClickListener(v ->
                BottomNav.openList(this, null));
        findViewById(R.id.actionDepartments).setOnClickListener(v ->
                startActivity(new Intent(this, DepartmentsActivity.class)));
        findViewById(R.id.actionAbsents).setOnClickListener(v ->
                BottomNav.openList(this, EmployeeData.EXTRA_FILTER_ABSENT));
        findViewById(R.id.btnSeeAllDepts).setOnClickListener(v ->
                startActivity(new Intent(this, DepartmentsActivity.class)));

        BottomNav.highlight(this, BottomNav.HOME);
        BottomNav.setupClicks(this, BottomNav.HOME);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshDashboard();
    }

    private void refreshDashboard() {
        int total = EmployeeData.getEmployees().size();
        int absents = EmployeeData.countAbsents();
        int presents = total - absents;
        int rate = total == 0 ? 0 : Math.round(presents * 100f / total);

        tvTotal.setText(String.valueOf(total));
        tvDepartments.setText(String.valueOf(departments.length));
        tvAbsences.setText(String.valueOf(absents));

        progressPresence.setProgress(rate);
        tvPresenceRate.setText(getString(R.string.percent, rate));
        tvPresenceDetail.setText(getString(R.string.presence_detail, presents, total));

        buildDepartmentBreakdown(total);
    }

    private void buildDepartmentBreakdown(int total) {
        deptBreakdown.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (String dept : departments) {
            View row = inflater.inflate(R.layout.item_department_row, deptBreakdown, false);
            int count = EmployeeData.countByDepartment(dept);

            ((TextView) row.findViewById(R.id.tvRowName)).setText(dept);
            ((TextView) row.findViewById(R.id.tvRowCount)).setText(getString(R.string.employee_count, count));
            ProgressBar bar = row.findViewById(R.id.progressRow);
            bar.setMax(Math.max(total, 1));
            bar.setProgress(count);

            row.setOnClickListener(v -> {
                Intent intent = new Intent(this, EmployeesActivity.class);
                intent.putExtra(EmployeeData.EXTRA_FILTER_DEPARTMENT, dept);
                startActivity(intent);
            });
            deptBreakdown.addView(row);
        }
    }
}
