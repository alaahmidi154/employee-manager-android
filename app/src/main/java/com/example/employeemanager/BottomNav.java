package com.example.employeemanager;

import android.app.Activity;
import android.content.Intent;
import android.widget.ImageView;


public final class BottomNav {

    public static final int HOME = 0;
    public static final int EMPLOYEES = 1;
    public static final int DEPARTMENTS = 2;

    private BottomNav() { }


    public static void highlight(Activity activity, int selected) {
        style(activity, activity.findViewById(R.id.navHome), selected == HOME);
        style(activity, activity.findViewById(R.id.navEmployees), selected == EMPLOYEES);
        style(activity, activity.findViewById(R.id.navDepartments), selected == DEPARTMENTS);
        style(activity, activity.findViewById(R.id.navAbsents), false);
    }


    public static void setupClicks(Activity activity, int current) {
        activity.findViewById(R.id.navHome).setOnClickListener(v -> {
            if (current == HOME) return;
            Intent i = new Intent(activity, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            activity.startActivity(i);
        });
        activity.findViewById(R.id.navEmployees).setOnClickListener(v -> {
            if (current != EMPLOYEES) openList(activity, null);
        });
        activity.findViewById(R.id.navDepartments).setOnClickListener(v -> {
            if (current != DEPARTMENTS) activity.startActivity(new Intent(activity, DepartmentsActivity.class));
        });
        activity.findViewById(R.id.navAdd).setOnClickListener(v -> openList(activity, EmployeeData.EXTRA_OPEN_ADD));
        activity.findViewById(R.id.navAbsents).setOnClickListener(v -> openList(activity, EmployeeData.EXTRA_FILTER_ABSENT));
    }


    public static void openList(Activity activity, String option) {
        Intent intent = new Intent(activity, EmployeesActivity.class);
        if (option != null) intent.putExtra(option, true);
        activity.startActivity(intent);
    }

    private static void style(Activity activity, ImageView item, boolean active) {
        if (active) {
            item.setBackgroundResource(R.drawable.bg_circle_ink);
            item.setColorFilter(activity.getColor(R.color.on_accent));
        } else {
            item.setBackground(null);
            item.setColorFilter(activity.getColor(R.color.ink_muted));
        }
    }

    static int dp(Activity activity, int value) {
        return Math.round(value * activity.getResources().getDisplayMetrics().density);
    }
}
