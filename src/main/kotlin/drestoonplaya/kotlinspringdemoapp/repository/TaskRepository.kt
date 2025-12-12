package drestoonplaya.kotlinspringdemoapp.repository

import drestoonplaya.kotlinspringdemoapp.entity.Task
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TaskRepository : JpaRepository<Task, Long> {

    // Синтаксис методов Query Methods такой же, как в Java.
    // Отличие лишь в объявлении функции через `fun` и указании типа возврата через `:`.
    fun findAllByIsCompleted(isCompleted: Boolean): List<Task>
}