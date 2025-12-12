package drestoonplaya.kotlinspringdemoapp.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

/**
 * Отличие от Java:
 * Используем `data class`
 *
 * Что делает `data class` за нас:
 * - Генерирует корректные equals/hashCode/toString
 * - Генерирует метод copy() (аналог toBuilder().build())
 * - Генерирует componentN() функции для деструктуризации
 */

data class TaskCreateRequest(
    // Валидация вешается прямо на параметры конструктора
    // В Java аннотации часто дублируются на полях и в геттерах
    @field:NotBlank(message = "Title не может быть пустым")
    @field:Size(min = 3, max = 100)
    val title: String,

    val description: String?
)

data class TaskResponse(
    val id: Long,
    val title: String,
    val description: String?,
    val isCompleted: Boolean,
    val createdAt: String
)