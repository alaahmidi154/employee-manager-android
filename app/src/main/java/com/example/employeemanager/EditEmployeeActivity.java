package com.example.employeemanager;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;


public class   EditEmployeeActivity extends AppCompatActivity {

    private EmployeeForm form;
    private int employeeId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_employee);

        form = new EmployeeForm(this);


        Intent intent = getIntent();
        employeeId = intent.getIntExtra(EmployeeData.EXTRA_ID, -1);
        if (savedInstanceState == null) {
            form.fill(EmployeeData.getEmployee(intent));
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnSave).setOnClickListener(v -> save());
    }

    private void save() {
        if (!form.validate()) return;

        Employee updated = form.read(employeeId);

        Intent result = new Intent();
        EmployeeData.putEmployee(result, updated);
        setResult(RESULT_OK, result);
        finish();
    }
}
