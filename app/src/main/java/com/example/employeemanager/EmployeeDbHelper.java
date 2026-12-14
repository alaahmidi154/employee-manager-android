package com.example.employeemanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;



public class EmployeeDbHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "employees.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE = "employees";
    private static final String COL_ID = "id";
    private static final String COL_NOM = "nom";
    private static final String COL_PRENOM = "prenom";
    private static final String COL_EMAIL = "email";
    private static final String COL_TEL = "telephone";
    private static final String COL_POSTE = "poste";
    private static final String COL_DEPT = "departement";
    private static final String COL_DATE = "date_recrutement";
    private static final String COL_ABSENT = "absent";

    public EmployeeDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NOM + " TEXT NOT NULL, "
                + COL_PRENOM + " TEXT NOT NULL, "
                + COL_EMAIL + " TEXT, "
                + COL_TEL + " TEXT, "
                + COL_POSTE + " TEXT, "
                + COL_DEPT + " TEXT, "
                + COL_DATE + " TEXT, "
                + COL_ABSENT + " INTEGER DEFAULT 0)");
    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public int insert(Employee e) {
        SQLiteDatabase db = getWritableDatabase();
        long id = db.insert(TABLE, null, toValues(e));
        return (int) id;
    }

    public ArrayList<Employee> getAll() {
        ArrayList<Employee> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE, null, null, null, null, null, COL_ID + " ASC");
        while (c.moveToNext()) {
            list.add(new Employee(
                    c.getInt(c.getColumnIndexOrThrow(COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_NOM)),
                    c.getString(c.getColumnIndexOrThrow(COL_PRENOM)),
                    c.getString(c.getColumnIndexOrThrow(COL_EMAIL)),
                    c.getString(c.getColumnIndexOrThrow(COL_TEL)),
                    c.getString(c.getColumnIndexOrThrow(COL_POSTE)),
                    c.getString(c.getColumnIndexOrThrow(COL_DEPT)),
                    c.getString(c.getColumnIndexOrThrow(COL_DATE)),
                    c.getInt(c.getColumnIndexOrThrow(COL_ABSENT)) == 1));
        }
        c.close();
        return list;
    }


    public void update(Employee e) {
        getWritableDatabase().update(TABLE, toValues(e), COL_ID + " = ?",
                new String[]{String.valueOf(e.getId())});
    }

    public void delete(int id) {
        getWritableDatabase().delete(TABLE, COL_ID + " = ?",
                new String[]{String.valueOf(id)});
    }

    private ContentValues toValues(Employee e) {
        ContentValues v = new ContentValues();
        v.put(COL_NOM, e.getNom());
        v.put(COL_PRENOM, e.getPrenom());
        v.put(COL_EMAIL, e.getEmail());
        v.put(COL_TEL, e.getTelephone());
        v.put(COL_POSTE, e.getPoste());
        v.put(COL_DEPT, e.getDepartement());
        v.put(COL_DATE, e.getDateRecrutement());
        v.put(COL_ABSENT, e.isAbsent() ? 1 : 0);
        return v;
    }
}
