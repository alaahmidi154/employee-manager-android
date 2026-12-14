<div align="center">

# 👥 Employee Manager

**An Android app to manage a company's staff: employees, departments and daily attendance, with a dashboard that shows the team at a glance.**
Built in **Java** with a local **SQLite** database, so it works fully offline.

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white)
![Min SDK](https://img.shields.io/badge/min_SDK-24_(Android_7.0)-C2552B?style=for-the-badge)
![UI](https://img.shields.io/badge/UI-French-1C1715?style=for-the-badge)

</div>

---

## 📸 Screenshots

<p align="center">
  <img src="docs/screenshots/dashboard.jpg" width="220" alt="Dashboard"/>
  <img src="docs/screenshots/dashboard-2.jpg" width="220" alt="Quick actions and head count per department"/>
  <img src="docs/screenshots/employees.jpg" width="220" alt="Employee list with search and filters"/>
</p>
<p align="center">
  <img src="docs/screenshots/departments.jpg" width="220" alt="Departments"/>
  <img src="docs/screenshots/form-add.jpg" width="220" alt="New employee form"/>
  <img src="docs/screenshots/form-edit.jpg" width="220" alt="Edit an employee"/>
</p>
<p align="center">
  <img src="docs/screenshots/delete-confirm.jpg" width="220" alt="Delete confirmation"/>
</p>

## ✨ Features

### 📊 Dashboard
- Total number of **employees**, **departments** and **absences today**
- **Attendance rate** shown as a progress ring (present / total)
- **Breakdown by department** with a bar for each one
- **Quick actions:** add an employee, open the list, the departments or today's absentees in one tap
- Tap the search bar to jump straight into search

### 👤 Employees
- Full **CRUD**: add, view, edit and delete employees
- **Live search** across name, job title, department and phone number (spaces ignored)
- **Filter chips**: everyone, absent today, or one department
- **Details screen** with contact information and attendance status
- **Delete confirmation** dialog so nothing is removed by accident

### 🏢 Departments
- List of the departments (IT, HR, Accounting, Marketing) with their head count
- Tap a department to open its employees, already filtered

### 📝 Smart form
One reusable form component (`EmployeeForm`) shared by the *Add* and *Edit* screens, with validation:
- required first and last name
- **e-mail format** checked with Android's `Patterns.EMAIL_ADDRESS`
- **phone number** must have 8 digits (Tunisian format)
- **hire date** picked with a `DatePickerDialog`
- department chosen from a **spinner**, plus an **"absent today"** checkbox

### 🧭 Navigation
- **Floating bottom navigation bar** shared across screens: Home · Employees · Departments · Absences, with a central **"+" button** to add an employee from anywhere
- Screens talk to each other with **Intents and extras** (employee id, filters, edit/delete actions)

## 🏗️ Architecture

```
Activities (Main · Employees · Details · Add · Edit · Departments)
        │   Intents + extras
        ▼
EmployeeData ── repository: in-memory list + statistics (counts, absences, per department)
        │
        ▼
EmployeeDbHelper (SQLiteOpenHelper) ── insert · getAll · update · delete
        │
        ▼
SQLite database: employees.db
```

| Class | Role |
|---|---|
| `MainActivity` | Dashboard: totals, attendance ring, department breakdown |
| `EmployeesActivity` | List, live search, filter chips, delete confirmation |
| `EmployeeDetailsActivity` | Employee profile, edit and delete actions |
| `AddEmployeeActivity` / `EditEmployeeActivity` | Create and update screens |
| `EmployeeForm` | Shared form logic and validation |
| `DepartmentsActivity` | Departments with their head count |
| `EmployeeAdapter` / `DepartmentAdapter` | List adapters |
| `BottomNav` | Shared bottom navigation (4 tabs + add button) |
| `EmployeeData` | Repository and statistics, loads **sample data** on first launch |
| `EmployeeDbHelper` | SQLite schema and CRUD queries |
| `Employee` | Data model |

## 🗄️ Database

Table **`employees`**:

| Column | Type | Notes |
|---|---|---|
| `id` | INTEGER | primary key, auto-increment |
| `nom` | TEXT | last name, required |
| `prenom` | TEXT | first name, required |
| `email` | TEXT | |
| `telephone` | TEXT | 8 digits |
| `poste` | TEXT | job title |
| `departement` | TEXT | |
| `date_recrutement` | TEXT | hire date |
| `absent` | INTEGER | 0 / 1, absent today |

Queries use **parameterised arguments** (`id = ?`), never string concatenation of user input.

## 🎨 Design

Custom design system instead of the default Material look: warm terracotta accent `#C2552B`, soft beige background, rounded cards, chips and pills, and the **Inter** and **Instrument Serif** typefaces. Every icon and background is a vector drawable.

## 🚀 Run it

**Requirements:** Android Studio, a device or emulator with Android 7.0 (API 24) or newer

```bash
git clone https://github.com/alaahmidi154/employee-manager-android.git
```

Open the folder in Android Studio, wait for Gradle sync, and press **▶ Run**. The app starts with a few sample employees so you can try everything right away.

## 🎯 What I practised

- Building a multi-screen Android app in **Java**
- **SQLite** persistence with `SQLiteOpenHelper`, cursors and parameterised queries
- Separating the UI from the data with a **repository** class
- **Reusable form** logic and input validation
- Turning raw data into **statistics** for a dashboard
- Designing a consistent, custom UI with styles and vector drawables

## 👩‍💻 Author

**Alaa Hmidi** · [GitHub](https://github.com/alaahmidi154) · [LinkedIn](https://www.linkedin.com/in/alaa-hmidi/)
