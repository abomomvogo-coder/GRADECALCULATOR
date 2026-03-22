package com.example.gradecalculator

data class Student(
    val id: Int,
    val name: String,
    val grades: List<Double>
)

data class Result(
    val student: Student,
    val average: Double,
    val mention: String,
    val status: String
)

fun calculateAverage(grades: List<Double>): Double =
    if (grades.isEmpty()) 0.0
    else grades.sum() / grades.size

fun getMention(average: Double): String = when {
    average >= 16.0 -> "Très Bien"
    average >= 14.0 -> "Bien"
    average >= 12.0 -> "Assez Bien"
    average >= 10.0 -> "Passable"
    else            -> "Insuffisant"
}

fun getStatus(average: Double): String =
    if (average >= 10.0) "Admis" else "Recalé"

fun processStudents(
    students: List<Student>,
    calculator: (List<Double>) -> Double
): List<Result> =
    students.map { student ->
        val avg = calculator(student.grades)
        Result(
            student = student,
            average = avg,
            mention = getMention(avg),
            status  = getStatus(avg)
        )
    }

fun Double.toFormattedString(): String =
    String.format("%.2f", this)

fun List<Result>.getAdmis(): List<Result> =
    this.filter { it.average >= 10.0 }

fun List<Result>.getRecales(): List<Result> =
    this.filter { it.average < 10.0 }