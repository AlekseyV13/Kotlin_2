package com.example

// Це опис того, з чого складається одна задача
data class Task(
    val name: String,
    val description: String,
    val priority: String
)

// Це наш тимчасовий "склад" задач (замість бази даних)
val taskRepository = mutableListOf(
    Task("Прибирання", "Прибрати кімнату", "Low"),
    Task("Код", "Доробити практичну роботу", "High")
)