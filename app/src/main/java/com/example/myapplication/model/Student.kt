package com.example.myapplication.model

data class Student(
    val id: Int,
    val fullName: String,
    val photoUrl: String,
    val institute: String,
    val age: Int,
    val isMilitary: Boolean,
    val debtsCount: Int
)