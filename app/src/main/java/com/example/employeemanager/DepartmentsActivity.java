package com.example.employeemanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;


public class DepartmentsActivity extends AppCompatActivity {

    private DepartmentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_departments);

        EmployeeData.init(this);

        String[] departments = getResources().getStringArray(R.array.departments);
        GridView grid = findViewById(R.id.gridAllDepartments);
        adapter = new DepartmentAdapter(this, departments);
        grid.setAdapter(adapter);

        grid.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, EmployeesActivity.class);
            intent.putExtra(EmployeeData.EXTRA_FILTER_DEPARTMENT, departments[position]);
            startActivity(intent);
        });


        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        BottomNav.highlight(this, BottomNav.DEPARTMENTS);
        BottomNav.setupClicks(this, BottomNav.DEPARTMENTS);
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }
}
