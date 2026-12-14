package com.example.employeemanager;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;


public class DepartmentAdapter extends BaseAdapter {

    private final String[] departments;
    private final LayoutInflater inflater;

    public DepartmentAdapter(Context context, String[] departments) {
        this.departments = departments;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return departments.length;
    }

    @Override
    public String getItem(int position) {
        return departments[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_department, parent, false);
            holder = new ViewHolder();
            holder.imgIcon = convertView.findViewById(R.id.imgDeptIcon);
            holder.tvName = convertView.findViewById(R.id.tvDeptName);
            holder.tvCount = convertView.findViewById(R.id.tvDeptCount);
            holder.progress = convertView.findViewById(R.id.progressDept);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        String name = getItem(position);
        int count = EmployeeData.countByDepartment(name);
        int total = EmployeeData.getEmployees().size();

        holder.tvName.setText(name);
        holder.tvCount.setText(convertView.getContext().getString(R.string.employee_count, count));
        holder.imgIcon.setImageResource(iconFor(name));
        holder.progress.setMax(Math.max(total, 1));
        holder.progress.setProgress(count);

        return convertView;
    }


    private int iconFor(String department) {
        switch (department) {
            case "Informatique":        return R.drawable.ic_computer;
            case "Ressources humaines": return R.drawable.ic_people;
            case "Comptabilité":        return R.drawable.ic_bar_chart;
            case "Marketing":           return R.drawable.ic_trending_up;
            default:                    return R.drawable.ic_business;
        }
    }


    static class ViewHolder {
        ImageView imgIcon;
        TextView tvName;
        TextView tvCount;
        ProgressBar progress;
    }
}
