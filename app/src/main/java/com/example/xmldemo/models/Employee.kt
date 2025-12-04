package com.example.xmldemo.models

import com.example.xmldemo.enums.CarModelEnums
import com.example.xmldemo.enums.EmployeeRoleEnums

data class Employee(
    val name: String,
    val age: Int,
    val bio: String,
    val role: EmployeeRoleEnums,
    val carModel: CarModelEnums,
    val salary: Double,
    val photoUrl: String
)
