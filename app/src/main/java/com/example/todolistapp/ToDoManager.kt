package com.example.todolistapp

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.datastore.dataStore
import kotlinx.coroutines.flow.Flow
import androidx.datastore.core.DataStore
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<TaskList> by dataStore(
    fileName = "task_schema.pb",
    serializer = TaskSerializer
)

class ToDoManager(private val context: Context){
    fun getTasks(): Flow<List<TaskType>> {
        return context.dataStore.data.map { storedList ->
            storedList.tasksList
        }
    }

    fun toggleTaskPriority(task: TaskType, index: Int) {

    }
    fun addTask(task: String, index: Int, priority: Boolean) {
        val taskName = task
        val task = TaskType.newBuilder()
            .setName(taskName)
            .setPriority(priority)
            .build()
    }



    fun removeTask(index: Int) {
        _toDoTasks.removeAt(index)
    }
}
