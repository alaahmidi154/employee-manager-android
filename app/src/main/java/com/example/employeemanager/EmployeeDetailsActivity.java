package com.example.employeemanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class EmployeeDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        Employee e = EmployeeData.getEmployee(getIntent());

        ((TextView) findViewById(R.id.tvDetailInitials)).setText(e.getInitiales());
        ((TextView) findViewById(R.id.tvDetailName)).setText(e.getNomComplet());
        ((TextView) findViewById(R.id.tvDetailPosition)).setText(e.getPoste());
        ((TextView) findViewById(R.id.tvDetailEmail)).setText(e.getEmail());
        ((TextView) findViewById(R.id.tvDetailPhone)).setText(e.getTelephone());
        ((TextView) findViewById(R.id.tvDetailPositionRow)).setText(e.getPoste());
        ((TextView) findViewById(R.id.tvDetailDepartment)).setText(e.getDepartement());
        ((TextView) findViewById(R.id.tvDetailDate)).setText(e.getDateRecrutement());

        TextView tvStatus = findViewById(R.id.tvDetailStatus);
        if (e.isAbsent()) {
            tvStatus.setText(R.string.status_absent);
            tvStatus.setTextColor(getColor(R.color.red));
            tvStatus.setBackgroundResource(R.drawable.bg_badge_red);
        } else {
            tvStatus.setText(R.string.status_present);
            tvStatus.setTextColor(getColor(R.color.green));
            tvStatus.setBackgroundResource(R.drawable.bg_badge_green);
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnEdit).setOnClickListener(v -> sendAction(e.getId(), EmployeeData.ACTION_EDIT));
        findViewById(R.id.btnDelete).setOnClickListener(v -> sendAction(e.getId(), EmployeeData.ACTION_DELETE));
    }

    private void sendAction(int id, String action) {
        Intent result = new Intent();
        result.putExtra(EmployeeData.EXTRA_ID, id);
        result.putExtra(EmployeeData.EXTRA_ACTION, action);
        setResult(RESULT_OK, result);
        finish();
    }
}
