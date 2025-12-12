package drestoonplaya.kotlinspringdemoapp.service

import drestoonplaya.kotlinspringdemoapp.dto.TaskCreateRequest
import drestoonplaya.kotlinspringdemoapp.dto.TaskResponse
import drestoonplaya.kotlinspringdemoapp.mapper.toEntity
import drestoonplaya.kotlinspringdemoapp.mapper.toResponse
import drestoonplaya.kotlinspringdemoapp.repository.TaskRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class TaskService(
    private val repository: TaskRepository
) {

    @Transactional
    fun createTask(request: TaskCreateRequest): TaskResponse {
        val task = request.toEntity()
        val savedTask = repository.save(task)
        return savedTask.toResponse()
    }

    @Transactional(readOnly = true)
    fun getTaskById(id: Long): TaskResponse {
        // Отличие от Java: Работа с Optional
        // `findById` возвращает Java Optional
        // Мы используем `orElseThrow` с лямбдой (в Kotlin {параметры -> тело} вместо (параметры) -> {тело})
        // Если бы мы хотели получить null, использовали бы расширение .getOrNull()
        val task = repository.findById(id)
            .orElseThrow { EntityNotFoundException("Task с id $id - не найдена") }

        return task.toResponse()
    }

    @Transactional(readOnly = true)
    fun getAllTasks(): List<TaskResponse> {
        // Использование Stream API в Kotlin часто заменяется на нативные функции коллекций (map, filter)
        // Здесь `map` - это не Java Stream, а inline-функция Kotlin, работающая быстрее (меньше оверхеда на создание объектов стрима)
        return repository.findAll().map { it.toResponse() }
    }

    @Transactional
    fun updateTaskStatus(id: Long, isCompleted: Boolean): TaskResponse {
        val task = repository.findById(id)
            .orElseThrow { EntityNotFoundException("Task not found") }

        // Отличие от Java: Scope function `apply`
        // Позволяет выполнить код в контексте объекта
        // Вместо:
        // task.setCompleted(isCompleted);
        // repository.save(task);
        // Мы пишем:
        task.apply {
            this.isCompleted = isCompleted // 'this' можно опустить, если нет конфликта имен
        }

        // Объект уже изменен (JPA Dirty Checking сработает при выходе из транзакции),
        // но явный save часто используют для возврата обновленной сущности
        return repository.save(task).toResponse()
    }

    @Transactional
    fun deleteTask(id: Long) {
        if (!repository.existsById(id)) {
            throw EntityNotFoundException("Task not found")
        }
        repository.deleteById(id)
    }
}