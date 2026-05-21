package com.stepitacademy.studentroster

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Sample student data.
        // In a real app this would come from a database, a JSON file, or an API.
        val students = listOf(
            Student("STEP2024001", "Sok Sophea"),
            Student("STEP2024002", "Chan Dara"),
            Student("STEP2024003", "Ly Sovann"),
            Student("STEP2024004", "Heng Sreypov"),
            Student("STEP2024005", "Pich Makara"),
            Student("STEP2024006", "Nuon Sochea"),
            Student("STEP2024007", "Ros Vichet"),
            Student("STEP2024008", "Meas Chantrea"),
            Student("STEP2024009", "Sam Bopha"),
            Student("STEP2024010", "Kem Veasna"),
            Student("STEP2024011", "Tep Channary"),
            Student("STEP2024012", "Mao Sokha"),
            Student("STEP2024013", "Yim Chamroeun"),
            Student("STEP2024014", "Phal Sreyleak"),
            Student("STEP2024015", "Kong Pisey")
        )

        // Three-step RecyclerView setup:

        // 1. Find the RecyclerView declared in activity_main.xml
        val rvStudents = findViewById<RecyclerView>(R.id.rvStudents)

        // 2. LayoutManager decides HOW items are arranged on screen.
        //    LinearLayoutManager = vertical list (the most common layout)
        rvStudents.layoutManager = LinearLayoutManager(this)

        // 2b. ItemDecoration draws a thin horizontal line between each row.
        //     DividerItemDecoration uses the platform's listDivider drawable by default.
        rvStudents.addItemDecoration(
            DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        )

        // 3. Adapter supplies the data, inflates each row view,
        //    and tells us back here which student was clicked.
        //    The trailing-lambda syntax below is equivalent to:
        //        StudentAdapter(students, { clickedStudent -> ... })
        rvStudents.adapter = StudentAdapter(students)
        { clickedStudent ->
            Toast.makeText(
                this,
                "Selected: ${clickedStudent.name} (${clickedStudent.id})",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
