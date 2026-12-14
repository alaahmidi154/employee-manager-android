package com.example.employeemanager;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Locale;

public class EmployeeForm {

    private final Activity activity;
    private final EditText etFirstName, etLastName, etEmail, etPhone, etPosition, etHireDate;
    private final Spinner spDepartment;
    private final CheckBox cbAbsent;
    private final String[] departments;

    public EmployeeForm(Activity activity) {
        this.activity = activity;
        etFirstName = activity.findViewById(R.id.etFirstName);
        etLastName = activity.findViewById(R.id.etLastName);
        etEmail = activity.findViewById(R.id.etEmail);
        etPhone = activity.findViewById(R.id.etPhone);
        etPosition = activity.findViewById(R.id.etPosition);
        etHireDate = activity.findViewById(R.id.etHireDate);
        spDepartment = activity.findViewById(R.id.spDepartment);
        cbAbsent = activity.findViewById(R.id.cbAbsent);
        departments = activity.getResources().getStringArray(R.array.departments);
        ArrayAdapter<String> deptAdapter =
                new ArrayAdapter<>(activity, R.layout.spinner_item, departments);
        deptAdapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spDepartment.setAdapter(deptAdapter);

        etHireDate.setOnClickListener(v -> showDatePicker());
    }

    public void fill(Employee e) {
        etFirstName.setText(e.getPrenom());
        etLastName.setText(e.getNom());
        etEmail.setText(e.getEmail());
        etPhone.setText(e.getTelephone());
        etPosition.setText(e.getPoste());
        etHireDate.setText(e.getDateRecrutement());
        cbAbsent.setChecked(e.isAbsent());
        for (int i = 0; i < departments.length; i++) {
            if (departments[i].equals(e.getDepartement())) spDepartment.setSelection(i);
        }
    }

    public boolean validate() {
        boolean ok = true;

        ok &= required(etFirstName);
        ok &= required(etLastName);

        String email = text(etEmail);
        if (email.isEmpty()) {
            etEmail.setError(activity.getString(R.string.error_required));
            ok = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(activity.getString(R.string.error_email));
            ok = false;
        }

        String digits = text(etPhone).replace(" ", "");
        if (!digits.matches("\\d{8}")) {
            etPhone.setError(activity.getString(R.string.error_phone));
            ok = false;
        }

        ok &= required(etPosition);

        if (text(etHireDate).isEmpty()) {
            etHireDate.setError(activity.getString(R.string.error_date));
            Toast.makeText(activity, R.string.error_date, Toast.LENGTH_SHORT).show();
            ok = false;
        } else {
            etHireDate.setError(null);
        }
        return ok;
    }

    public Employee read(int id) {
        return new Employee(
                id,
                text(etLastName),
                text(etFirstName),
                text(etEmail),
                formatPhone(text(etPhone)),
                text(etPosition),
                (String) spDepartment.getSelectedItem(),
                text(etHireDate),
                cbAbsent.isChecked());
    }


    private boolean required(EditText field) {
        if (text(field).isEmpty()) {
            field.setError(activity.getString(R.string.error_required));
            return false;
        }
        return true;
    }

    private static String text(EditText field) {
        return field.getText().toString().trim();
    }

    private static String formatPhone(String phone) {
        String d = phone.replace(" ", "");
        return d.substring(0, 2) + " " + d.substring(2, 5) + " " + d.substring(5, 8);
    }

    private void showDatePicker() {
        Calendar cal = Calendar.getInstance();
        String current = text(etHireDate);
        if (current.matches("\\d{2}/\\d{2}/\\d{4}")) {
            String[] p = current.split("/");
            cal.set(Integer.parseInt(p[2]), Integer.parseInt(p[1]) - 1, Integer.parseInt(p[0]));
        }
        DatePickerDialog dialog = new DatePickerDialog(activity,
                (view, year, month, day) -> {
                    etHireDate.setText(String.format(Locale.FRANCE, "%02d/%02d/%04d", day, month + 1, year));
                    etHireDate.setError(null);
                },
                cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        dialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        dialog.show();
    }
}
