package com.example.viikkotehtava.domain

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val priority: Int,
    val dueDate: String,
    var done: Boolean
)
