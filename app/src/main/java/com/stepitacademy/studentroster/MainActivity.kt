package com.stepitacademy.studentroster

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Sample student data.
        // In a real app this would come from a database, a JSON file, or an API.
        val students = listOf(
            Student("STEP2024001", "Sok Sophea", "sophea@step.edu"),
            Student("STEP2024002", "Chan Dara", "dara@step.edu"),
            Student("STEP2024003", "Ly Sovann", "sovann@step.edu"),
            Student("STEP2024004", "Heng Sreypov", "sreypov@step.edu"),
            Student("STEP2024005", "Pich Makara", "makara@step.edu"),
            Student("STEP2024006", "Nuon Sochea", "sochea@step.edu"),
            Student("STEP2024007", "Ros Vichet", "vichet@step.edu"),
            Student("STEP2024008", "Meas Chantrea", "chantrea@step.edu"),
            Student("STEP2024009", "Sam Bopha", "bopha@step.edu"),
            Student("STEP2024010", "Kem Veasna", "veasna@step.edu"),
            Student("STEP2024011", "Tep Channary", "channary@step.edu"),
            Student("STEP2024012", "Mao Sokha", "sokha@step.edu"),
            Student("STEP2024013", "Yim Chamroeun", "chamroeun@step.edu"),
            Student("STEP2024014", "Phal Sreyleak", "sreyleak@step.edu"),
            Student("STEP2024015", "Kong Pisey", "pisey@step.edu")
        )

        // Three-step RecyclerView setup:

        // 1. Find the RecyclerView declared in activity_main.xml
        val rvStudents = findViewById<RecyclerView>(R.id.rvStudents)

        // 2. LayoutManager decides HOW items are arranged on screen.
        //    M3: GridLayoutManager arranges items in a grid — here, 2 columns.
        rvStudents.layoutManager = GridLayoutManager(this, 2)

        // 2b. ItemDecoration draws a thin horizontal line between each row.
        //     DividerItemDecoration uses the platform's listDivider drawable by default.
        val divider = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        ContextCompat.getDrawable(this, R.drawable.divider_student)?.let {
            divider.setDrawable(it)

        }
        rvStudents.addItemDecoration(divider)

        // M1: sort the list alphabetically by name BEFORE handing it to the adapter.
        //     sortedBy returns a NEW list; the original `students` is left untouched.
        val sortedStudents = students.sortedBy { it.name }

        // 3. Adapter supplies the data, inflates each row view,
        //    and tells us back here which student was clicked.
        rvStudents.adapter = StudentAdapter(sortedStudents) { clickedStudent ->
            Toast.makeText(
                this,
                "Selected: ${clickedStudent.name} (${clickedStudent.id})",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
