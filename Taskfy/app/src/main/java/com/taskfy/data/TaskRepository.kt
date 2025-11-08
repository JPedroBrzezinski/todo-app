package com.taskfy.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskRepository(private val taskDao: TaskDao) {
    // Pega todas as tarefas do banco
    fun getAll(): Flow<List<Task>>{
        return taskDao.getAll().map { entities ->
            entities.map { entity ->
                Task(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description,
                    isCompleted = entity.isCompleted,

//                    date = entity.date
                )
            }
        }
    }

    suspend fun getBy(id: Long): Task? {
        return taskDao.getBy(id)?.let { entity ->
            Task(
                id = entity.id,
                title = entity.title,
                description = entity.description,
                isCompleted = entity.isCompleted,
            )
        }

    }

    // Insere uma tarefa
    suspend fun insert(title: String, description: String?, id: Long?) {
        val entity = id?.let{
            taskDao.getBy(it)?.copy(
                title = title,
                description = description,

            )
        } ?: Task(
            title = title,
            description = description,
            isCompleted = false,

        )

        taskDao.insert(entity)
    }

    suspend fun updateCompleted(id: Long, isCompleted: Boolean) {
        val existingEntity = taskDao.getBy(id) ?: return
        val updatedEntity = existingEntity.copy(isCompleted = isCompleted)
        taskDao.insert(updatedEntity)
    }

    // Deleta uma tarefa
    suspend fun delete(id: Long) {
        val existingEntity = taskDao.getBy(id) ?: return
        taskDao.delete(existingEntity)
    }
}