package com.taskflow.app.ui

import android.app.Application
import androidx.lifecycle.*
import com.taskflow.app.TaskFlowApp
import com.taskflow.app.data.Task
import com.taskflow.app.data.TaskCategory
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = (application as TaskFlowApp).database.taskDao()

    val allTasks: LiveData<List<Task>> = dao.getAllTasks()

    fun getTasksByCategory(category: TaskCategory): LiveData<List<Task>> {
        return dao.getTasksByCategory(category.name)
    }

    fun getActiveCount(category: TaskCategory): LiveData<Int> {
        return dao.getActiveCountByCategory(category.name)
    }

    fun addTask(title: String, category: TaskCategory, timeStamp: String? = null) {
        viewModelScope.launch {
            dao.insert(
                Task(
                    title = title,
                    category = category.name,
                    timeStamp = timeStamp
                )
            )
        }
    }

    fun toggleComplete(task: Task) {
        viewModelScope.launch {
            dao.setCompleted(task.id, !task.isCompleted)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            dao.delete(task)
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            dao.update(task)
        }
    }

    fun clearCompleted(category: TaskCategory) {
        viewModelScope.launch {
            dao.deleteCompletedInCategory(category.name)
        }
    }
}
