package com.taskflow.app.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks WHERE category = :category ORDER BY isCompleted ASC, sortOrder ASC, createdAt DESC")
    fun getTasksByCategory(category: String): LiveData<List<Task>>

    @Query("SELECT COUNT(*) FROM tasks WHERE category = :category AND isCompleted = 0")
    fun getActiveCountByCategory(category: String): LiveData<Int>

    @Query("SELECT * FROM tasks ORDER BY isCompleted ASC, sortOrder ASC, createdAt DESC")
    fun getAllTasks(): LiveData<List<Task>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: Task): Long

    @Update
    suspend fun update(task: Task)

    @Delete
    suspend fun delete(task: Task)

    @Query("UPDATE tasks SET isCompleted = :completed WHERE id = :taskId")
    suspend fun setCompleted(taskId: Long, completed: Boolean)

    @Query("DELETE FROM tasks WHERE isCompleted = 1 AND category = :category")
    suspend fun deleteCompletedInCategory(category: String)
}
