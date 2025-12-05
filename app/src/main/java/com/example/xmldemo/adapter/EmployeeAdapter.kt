package com.example.xmldemo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.xmldemo.models.Employee

class EmployeeAdapter(private val employees: List<Employee>) :
    RecyclerView.Adapter<EmployeeViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmployeeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.employee_item, parent, false)
        val glide = Glide.with(parent.context)

        return EmployeeViewHolder(view, glide)
    }

    override fun onBindViewHolder(holder: EmployeeViewHolder, position: Int) {
        val employee = employees[position]
        holder.bindData(employee)
    }

    override fun getItemCount(): Int {
        return employees.size
    }
}
