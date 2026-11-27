package com.example.kurishi

// Foydalanuvchi (tizimga kirgan odam)
data class User(val id: Int, val name: String, val contact: String)

// Bitta dars: matn, mavzu, "rasm" (emoji) va ixtiyoriy video havola
data class Lesson(
    val id: Int,
    val title: String,
    val topic: String,
    val text: String,
    val emoji: String,
    val videoUrl: String?
)

// Test savoli: matn, variantlar va to'g'ri variantning raqami (0 dan boshlanadi)
data class Question(val text: String, val options: List<String>, val correctIndex: Int)

// Kurs: darslar va test savollari bilan
data class Course(
    val id: Int,
    val title: String,
    val description: String,
    val emoji: String,
    val lessons: List<Lesson>,
    val questions: List<Question>
)

// Foydalanuvchi topshirgan test natijasi
data class TestResult(val courseId: Int, val score: Int, val total: Int, val takenAt: Long)