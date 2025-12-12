package drestoonplaya.kotlinspringdemoapp.entity

import jakarta.persistence.*
import java.time.LocalDateTime

/**
 * Описание таблицы tasks в базе данных
 */

@Entity
@Table(name = "tasks")
class Task(

    // Отличие от Java: Первичный конструктор объявлен прямо в заголовке класса.
    // Нам не нужно писать "this.title = title" внутри тела конструктора.

    @Column(nullable = false)
    var title: String,

    // Отличие от Java: Тип `String?` означает, что поле может быть null
    // В Java любой ссылочный тип может быть null неявно, здесь - строгий контракт
    @Column(columnDefinition = "TEXT")
    var description: String? = null, // Значение по умолчанию (= null) позволяет не передавать это поле в конструктор

    @Column(nullable = false)
    var isCompleted: Boolean = false, // Значение по умолчанию, аналог инициализации поля при объявлении в Java

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null, // ID null до сохранения в БД. В Java обычно используют Long (обертку)

    @Column(name = "created_at")
    val createdAt: LocalDateTime = LocalDateTime.now() // val = immutable (final), поле задается один раз при создании

) {
    // Нам нужно кастомное поведение equals/hashCode (только по ID), переопределяем их здесь, как в Java
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Task) return false
        return id != null && id == other.id
    }

    override fun hashCode(): Int {
        return 31 // Константный хэш для корректной работы в Set до и после сохранения (JPA best practice).
    }
}