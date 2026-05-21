package com.stepitacademy.studentroster

/**
 * Data model for a student.
 *
 * Using a `data class` gives us equals(), hashCode(), toString(), and copy()
 * for free — useful later when we move to DiffUtil and list updates.
 */
data class Student(
    val id: String,
    val name: String,
    val email: String
)
