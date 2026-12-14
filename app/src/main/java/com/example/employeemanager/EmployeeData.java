package com.example.employeemanager;

import android.content.Context;
import android.content.Intent;

import java.util.ArrayList;

public final class EmployeeData {

    public static final boolean USE_DATABASE = true;

    public static final String EXTRA_ID = "extra_id";
    public static final String EXTRA_NOM = "extra_nom";
    public static final String EXTRA_PRENOM = "extra_prenom";
    public static final String EXTRA_EMAIL = "extra_email";
    public static final String EXTRA_TELEPHONE = "extra_telephone";
    public static final String EXTRA_POSTE = "extra_poste";
    public static final String EXTRA_DEPARTEMENT = "extra_departement";
    public static final String EXTRA_DATE = "extra_date";
    public static final String EXTRA_ABSENT = "extra_absent";

    public static final String EXTRA_ACTION = "extra_action";
    public static final String ACTION_EDIT = "edit";
    public static final String ACTION_DELETE = "delete";

    public static final String EXTRA_FILTER_DEPARTMENT = "extra_filter_department";
    public static final String EXTRA_OPEN_ADD = "extra_open_add";
    public static final String EXTRA_FILTER_ABSENT = "extra_filter_absent";
    public static final String EXTRA_FOCUS_SEARCH = "extra_focus_search";

    private static final ArrayList<Employee> employees = new ArrayList<>();
    private static int nextId = 1;
    private static boolean loaded = false;
    private static EmployeeDbHelper db;

    private EmployeeData() { }

    public static void init(Context context) {
        if (loaded) return;
        loaded = true;

        if (USE_DATABASE) {
            db = new EmployeeDbHelper(context.getApplicationContext());
            ArrayList<Employee> fromDb = db.getAll();
            if (fromDb.isEmpty()) {
                for (Employee e : sampleEmployees()) {
                    e.setId(db.insert(e));
                    employees.add(e);
                }
            } else {
                employees.addAll(fromDb);
            }
        } else {
            for (Employee e : sampleEmployees()) {
                e.setId(nextId++);
                employees.add(e);
            }
        }
    }

    public static ArrayList<Employee> getEmployees() {
        return employees;
    }

    public static Employee findById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public static int saveNew(Employee e) {
        if (USE_DATABASE) return db.insert(e);
        return nextId++;
    }

    public static void saveUpdate(Employee e) {
        if (USE_DATABASE) db.update(e);
    }

    public static void saveDelete(Employee e) {
        if (USE_DATABASE) db.delete(e.getId());
    }


    public static int countAbsents() {
        int n = 0;
        for (Employee e : employees) if (e.isAbsent()) n++;
        return n;
    }

    public static int countByDepartment(String departement) {
        int n = 0;
        for (Employee e : employees) if (e.getDepartement().equals(departement)) n++;
        return n;
    }
    public static void putEmployee(Intent intent, Employee e) {
        intent.putExtra(EXTRA_ID, e.getId());
        intent.putExtra(EXTRA_NOM, e.getNom());
        intent.putExtra(EXTRA_PRENOM, e.getPrenom());
        intent.putExtra(EXTRA_EMAIL, e.getEmail());
        intent.putExtra(EXTRA_TELEPHONE, e.getTelephone());
        intent.putExtra(EXTRA_POSTE, e.getPoste());
        intent.putExtra(EXTRA_DEPARTEMENT, e.getDepartement());
        intent.putExtra(EXTRA_DATE, e.getDateRecrutement());
        intent.putExtra(EXTRA_ABSENT, e.isAbsent());
    }
    public static Employee getEmployee(Intent intent) {
        return new Employee(
                intent.getIntExtra(EXTRA_ID, -1),
                intent.getStringExtra(EXTRA_NOM),
                intent.getStringExtra(EXTRA_PRENOM),
                intent.getStringExtra(EXTRA_EMAIL),
                intent.getStringExtra(EXTRA_TELEPHONE),
                intent.getStringExtra(EXTRA_POSTE),
                intent.getStringExtra(EXTRA_DEPARTEMENT),
                intent.getStringExtra(EXTRA_DATE),
                intent.getBooleanExtra(EXTRA_ABSENT, false));
    }

    private static ArrayList<Employee> sampleEmployees() {
        ArrayList<Employee> list = new ArrayList<>();
        list.add(new Employee(0, "Ben Ali", "Ahmed", "ahmed.benali@univ.tn", "98 765 432",
                "Développeur", "Informatique", "15/09/2021", false));
        list.add(new Employee(0, "Trabelsi", "Sarra", "sarra.trabelsi@univ.tn", "92 345 678",
                "Analyste RH", "Ressources humaines", "03/02/2022", false));
        list.add(new Employee(0, "Gharbi", "Youssef", "youssef.gharbi@univ.tn", "93 111 222",
                "Comptable", "Comptabilité", "20/06/2020", true));
        list.add(new Employee(0, "Khalfalah", "Meriem", "meriem.khalfalah@univ.tn", "95 555 444",
                "Responsable Marketing", "Marketing", "11/01/2023", false));
        return list;
    }
}
