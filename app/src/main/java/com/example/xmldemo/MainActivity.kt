package com.example.xmldemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.xmldemo.enums.CarModelEnums
import com.example.xmldemo.enums.EmployeeRoleEnums
import com.example.xmldemo.models.Employee

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val employeeRecyclerView: RecyclerView = findViewById(R.id.myRecyclerView)
        val employeeList = createStaticEmployeeData()
        val adpater = EmployeeAdapter(employeeList)

        employeeRecyclerView.adapter = adpater
        employeeRecyclerView.layoutManager = LinearLayoutManager(this)

    }

    private fun createStaticEmployeeData(): List<Employee> {
        return listOf(
            Employee(
                name = "Alice Johnson",
                age = 30,
                salary = 18880.00,
                role = EmployeeRoleEnums.PROJECT_MANAGER,
                bio = "Manages the Android and iOS development teams.",
                carModel = CarModelEnums.BMW,
                photoUrl = "https://example.com/photo_alice.jpg"
            ),
            Employee(
                name = "Bob Williams",
                age = 28,
                salary = 18880.00,
                role = EmployeeRoleEnums.ANDROID_DEVELOPER,
                bio = "Expert in Kotlin and Jetpack Compose.",
                carModel = CarModelEnums.TOYOTA,
                photoUrl = "https://example.com/photo_bob.jpg"
            ),
            Employee(
                name = "Charlie Brown",
                age = 35,
                salary = 18880.00,
                role = EmployeeRoleEnums.IOS_DEVELOPER,
                bio = "Loves building beautiful and performant iOS apps with Swift.",
                carModel = CarModelEnums.FORD,
                photoUrl = "https://example.com/photo_charlie.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
            Employee(
                name = "Diana Miller",
                age = 26,
                salary = 18880.00,
                role = EmployeeRoleEnums.DESIGNER,
                bio = "Passionate about creating intuitive and engaging user interfaces.",
                carModel = CarModelEnums.HONDA,
                photoUrl = "https://example.com/photo_diana.jpg"
            ),
        );
    }
}