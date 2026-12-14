package com.example.employeemanager;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;


public class AddEmployeeActivity extends AppCompatActivity {

    private EmployeeForm form;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_employee);

        form = new EmployeeForm(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnSave).setOnClickListener(v -> save());
    }

    private void save() {

        if (!form.validate()) return;

        Employee employee = form.read(-1);

        Intent result = new Intent();
        EmployeeData.putEmployee(result, employee);
        setResult(RESULT_OK, result);
        finish();
    }
}
