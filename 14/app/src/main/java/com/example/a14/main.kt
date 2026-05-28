package com.example.a14


fun processTasks(tasks: List<Task>, action: (Task) -> Unit) {
    tasks.forEach(action)
}

fun main() {

    val tasks = listOf(
        Task("Diseñar interfaz", 9, 5, true),
        Task("Crear base de datos", 10, 8, false),
        Task("Programar login", 8, 6, true),
        Task("Corregir errores", 7, 4, false),
        Task("Documentar proyecto", 6, 3, true),
        Task("Implementar API", 9, 7, false),
        Task("Hacer pruebas", 8, 5, true),
        Task("Optimizar código", 7, 4, false),
        Task("Subir a GitHub", 5, 2, true),
        Task("Preparar presentación", 8, 3, false)
    )

    println("===== TASK MANAGER =====")

    // Todas las tareas
    println("\nAll Tasks:")
    processTasks(tasks) {
        println(it)
    }

    // Tareas completadas
    val completedTasks = tasks.filter { it.completed }

    println("\nCompleted Tasks:")
    completedTasks.forEach {
        println(it)
    }

    // Tareas pendientes
    val pendingTasks = tasks.filter { !it.completed }

    println("\nPending Tasks:")
    pendingTasks.forEach {
        println(it)
    }

    // Solo nombres
    val taskNames = tasks.map { it.name }

    println("\nTask Names:")
    taskNames.forEach {
        println(it)
    }

    // Alta prioridad
    val highPriorityTasks = tasks.filter { it.priority >= 8 }

    println("\nHigh Priority Tasks:")
    highPriorityTasks.forEach {
        println(it)
    }

    // Ordenadas por prioridad
    val sortedTasks = tasks.sortedByDescending { it.priority }

    println("\nTasks Sorted by Priority:")
    sortedTasks.forEach {
        println(it)
    }

    // Total de horas
    val totalHours = tasks.sumOf { it.estimatedHours }

    println("\nTotal Estimated Hours:")
    println(totalHours)

    // Promedio
    val averageHours = tasks.map { it.estimatedHours }.average()

    println("\nAverage Estimated Hours:")
    println(averageHours)

    // Buscar tarea
    val searchTask = tasks.find { it.name == "Programar login" }

    println("\nSearch Result:")
    println(searchTask)

    // copy()
    val originalTask = Task("Actualizar documentación", 6, 2, false)

    val updatedTask = originalTask.copy(completed = true)

    println("\nUpdated Task:")
    println("Original: $originalTask")
    println("Updated: $updatedTask")
}