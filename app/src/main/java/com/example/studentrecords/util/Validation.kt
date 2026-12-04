package com.example.studentrecords.util

fun validateName(name: String): String? {
    return if (name.isBlank()) {
        "Name is required"
    } else {
        null
    }
}

fun validateCourse(course: String): String? {
    return if (course.isBlank()) {
        "Course is required"
    } else {
        null
    }
}

fun validateYearLevel(yearText: String): String? {
    val trimmed = yearText.trim()
    if (trimmed.isEmpty()) {
        return "Year level is required"
    }
    val year = trimmed.toIntOrNull()
        ?: return "Year level must be a valid number"
    if (year !in 1..6) {
        return "Year level must be between 1 and 6"
    }
    return null
}

fun validateStudent(name: String, course: String, yearText: String): String? {
    return validateName(name)
        ?: validateCourse(course)
        ?: validateYearLevel(yearText)
}