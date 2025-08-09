package com.swarajya.task.model

import utils.AppConstants

object TaskRepository {
    private val tasks = mutableListOf(
        Task("cleaning", "Clean the house", Priority.Low),
        Task("gardening", "Mow the lawn", Priority.Medium),
        Task("shopping", "Buy the groceries", Priority.High),
        Task("painting", "Paint the fence", Priority.Medium)
    )


    fun getAllTasks():List<Task> = tasks

    fun tasksByPriority(priority: Priority) = tasks.filter {
        it.priority.name == priority.name
    }

    fun taskByName(name: String) = tasks.find {
        it.name.equals(name, ignoreCase = true)
    }

    fun addTask(task: Task): Boolean {
        if (taskByName(task.name) != null) {
            return false
        }
       return tasks.add(task)
    }

    fun removeTask(name: String): Boolean {
       return tasks.removeIf { task -> task.name == name }
    }
}
