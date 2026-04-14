package com.ibrahim.tasktrack.data.repository

import com.ibrahim.tasktrack.data.local.Task
import com.ibrahim.tasktrack.data.local.TaskDao

class TaskRepository (
    private val taskDao : TaskDao
)
{
    val allTasks = taskDao.getAllTasks()

    suspend fun insertTask(task: Task)
    {
        taskDao.insertTask(task)
    }

    suspend fun updateTask(task: Task)
    {
        taskDao.updateTask(task)
    }

    suspend fun deleteTask(task: Task)
    {
        taskDao.deleteTask(task)
    }

}
