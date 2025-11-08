package com.taskfy.data

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String?,
    val isCompleted: Boolean,
//    val color: String,
//    val date: String
)

// mock data

val task1 = Task(
    id = 1,
    title = "Todo 1",
    description = "Description 1",
    isCompleted = false,
//    color = "Yellow",
//    date = "10/10/2025"
)

val task2 = Task(
    id = 2,
    title = "Todo 2",
    description = "Description 2",
    isCompleted = true,
//    color = "Red",
//    date = "12/08/2025"
)

val task3 = Task(
    id = 3,
    title = "Todo 3",
    description = "Description 3",
    isCompleted = false,
//    color = "Green",
//    date = "25/06/2025"
)
