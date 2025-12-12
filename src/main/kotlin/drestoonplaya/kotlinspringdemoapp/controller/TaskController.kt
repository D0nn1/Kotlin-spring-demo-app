package drestoonplaya.kotlinspringdemoapp.controller

import drestoonplaya.kotlinspringdemoapp.dto.TaskCreateRequest
import drestoonplaya.kotlinspringdemoapp.dto.TaskResponse
import drestoonplaya.kotlinspringdemoapp.service.TaskService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@Tag(name = "Контроллер Задач", description = "API для управления задачами (CRUD)")
@RestController
@RequestMapping("/api/tasks")
class TaskController(
    private val service: TaskService
) {

    @Operation(
        summary = "Создание новой задачи",
        description = "Позволяет создать новую задачу, передав ее заголовок и опциональное описание."
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createTask(@Valid @RequestBody request: TaskCreateRequest): TaskResponse {
        return service.createTask(request)
    }


    @Operation(
        summary = "Получение задачи по ID",
        description = "Возвращает одну задачу по ее уникальному идентификатору."
    )
    @GetMapping("/{id}")
    fun getTaskById(
        @Parameter(description = "Уникальный идентификатор задачи") @PathVariable id: Long
    ) = service.getTaskById(id)


    @Operation(summary = "Получение списка всех задач", description = "Возвращает список всех существующих задач.")
    @GetMapping
    fun getAllTasks() = service.getAllTasks()


    @Operation(
        summary = "Обновление статуса задачи",
        description = "Изменяет статус выполнения задачи на 'выполнена' или 'не выполнена'."
    )
    @PatchMapping("/{id}/status")
    fun updateTaskStatus(
        @Parameter(description = "ID задачи, у которой меняется статус") @PathVariable id: Long,
        @Parameter(description = "Новый статус: true - выполнена, false - не выполнена") @RequestParam completed: Boolean
    ) = service.updateTaskStatus(id, completed)


    @Operation(summary = "Удаление задачи", description = "Полностью удаляет задачу из системы по ее ID.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteTask(
        @Parameter(description = "ID задачи, которую нужно удалить") @PathVariable id: Long
    ) {
        service.deleteTask(id)
    }
}