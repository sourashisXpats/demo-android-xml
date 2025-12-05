package com.example.xmldemo

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.RequestManager
import com.example.xmldemo.enums.CarModelEnums
import com.example.xmldemo.enums.EmployeeRoleEnums
import com.example.xmldemo.models.Employee

class EmployeeViewHolder(
    containerView: View,
    private val imageLoader: RequestManager,
) : ViewHolder(containerView) {

    private val employeeNameView: TextView by lazy { containerView.findViewById(R.id.employeeName) }
    private val employeeRoleView: TextView by lazy { containerView.findViewById(R.id.employeeRole) }
    private val employeeAgeView: TextView by lazy { containerView.findViewById(R.id.age) }
    private val employeeBioView: TextView by lazy { containerView.findViewById(R.id.bio) }
    private val employeeCarModelView: TextView by lazy { containerView.findViewById(R.id.carModel) }
    private val employeeProfilePhotoView: ImageView by lazy { containerView.findViewById(R.id.profilePhoto) }


    fun bindData(employee: Employee) {
//        imageLoader.loadImage(employee.photoUrl, employeeProfilePhotoView)
        employeeNameView.text = employee.name
        employeeAgeView.text = "${employee.age}"
        employeeBioView.text = employee.bio
        employeeRoleView.text = when (employee.role) {
            EmployeeRoleEnums.ANDROID_DEVELOPER -> "Android Developer"
            EmployeeRoleEnums.IOS_DEVELOPER -> "IOS Developer"
            EmployeeRoleEnums.PROJECT_MANAGER -> "Project Manager"
            EmployeeRoleEnums.DESIGNER -> "Designer"
            EmployeeRoleEnums.QA_ENGINEER -> "QA Engineer"
        }
        employeeCarModelView.text = when (employee.carModel) {
            CarModelEnums.TOYOTA -> "Toyota"
            CarModelEnums.BMW -> "BMW"
            CarModelEnums.CHEVROLET -> "Chevrolet"
            CarModelEnums.FORD -> "Ford"
            CarModelEnums.HONDA -> "Honda"
        }
    }

}