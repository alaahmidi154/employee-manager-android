package com.example.employeemanager;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class EmployeeAdapter extends BaseAdapter {


    public interface OnEmployeeActionListener {
        void onEditClicked(Employee employee);
        void onDeleteClicked(Employee employee);
    }

    private static final int[] AVATAR_COLORS = {
            Color.parseColor("#C2552B"),
            Color.parseColor("#8E3F22"),
            Color.parseColor("#B07A3B"),
            Color.parseColor("#5E7C78"),
            Color.parseColor("#7A5C8E")
    };

    private final ArrayList<Employee> employees;
    private final LayoutInflater inflater;
    private final OnEmployeeActionListener listener;

    public EmployeeAdapter(Context context, ArrayList<Employee> employees,
                           OnEmployeeActionListener listener) {
        this.employees = employees;
        this.listener = listener;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return employees.size();
    }

    @Override
    public Employee getItem(int position) {
        return employees.get(position);
    }
    @Override
    public long getItemId(int position) {
        return employees.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_employee, parent, false);

            holder = new ViewHolder();
            holder.imgAvatar = convertView.findViewById(R.id.imgAvatar);
            holder.tvInitials = convertView.findViewById(R.id.tvInitials);
            holder.tvName = convertView.findViewById(R.id.tvName);
            holder.tvPosition = convertView.findViewById(R.id.tvPosition);
            holder.tvDepartment = convertView.findViewById(R.id.tvDepartment);
            holder.tvPhone = convertView.findViewById(R.id.tvPhone);
            holder.imgPhone = convertView.findViewById(R.id.imgPhone);
            holder.btnEdit = convertView.findViewById(R.id.btnEdit);
            holder.btnDelete = convertView.findViewById(R.id.btnDelete);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        final Employee employee = getItem(position);

        holder.tvInitials.setText(employee.getInitiales());
        holder.imgAvatar.setColorFilter(AVATAR_COLORS[Math.abs(employee.getId()) % AVATAR_COLORS.length]);
        holder.tvName.setText(employee.getNomComplet());
        holder.tvPosition.setText(employee.getPoste());
        holder.tvDepartment.setText(employee.getDepartement());
        holder.tvPhone.setText(employee.getTelephone());

        holder.btnEdit.setOnClickListener(v -> listener.onEditClicked(employee));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClicked(employee));

        return convertView;
    }

    static class ViewHolder {
        ImageView imgAvatar;
        TextView tvInitials;
        TextView tvName;
        TextView tvPosition;
        TextView tvDepartment;
        TextView tvPhone;
        ImageView imgPhone;
        ImageButton btnEdit;
        ImageButton btnDelete;
    }
}
