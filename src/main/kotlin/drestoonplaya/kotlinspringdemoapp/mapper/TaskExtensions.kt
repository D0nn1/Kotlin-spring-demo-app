package drestoonplaya.kotlinspringdemoapp.mapper

import drestoonplaya.kotlinspringdemoapp.dto.TaskCreateRequest
import drestoonplaya.kotlinspringdemoapp.dto.TaskResponse
import drestoonplaya.kotlinspringdemoapp.entity.Task

/**
 * Вариант 1: Блочное тело (Block Body)
 */
// Преобразование Entity -> DTO
fun Task.toResponse(): TaskResponse {
    return TaskResponse(
        id = this.id ?: throw IllegalStateException("ID сущности в ответе не может быть null"),
        title = this.title,
        description = this.description,
        isCompleted = this.isCompleted,
        createdAt = this.createdAt.toString()
    )
}

/**
 * Вариант 2: Тело-выражение (Expression Body)
 */
// Преобразование DTO -> Entity
fun TaskCreateRequest.toEntity(): Task = Task(
    title = this.title,
    description = this.description
    // id, isCompleted, createdAt проставляются значениями по умолчанию из Entity
)