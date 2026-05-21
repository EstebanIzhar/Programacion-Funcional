package com.example.act13

fun main() {

    val nombreCurso = "Programación en Kotlin"
    val nombreProfesor = "Profesor Esteban"
    val maxEstudiantes = 5

    val estudiantes = mutableListOf<String>()
    val calificaciones = mutableMapOf<String, Double>()
    val ciudades = mutableSetOf<String>()

    var aprobados = 0
    var reprobados = 0
    var suma = 0.0

    println("Curso: $nombreCurso")
    println("Profesor: $nombreProfesor")
    println("Máximo de estudiantes: $maxEstudiantes")

    for (i in 1..5) {

        print("Nombre del estudiante: ")
        val nombre = readLine()!!

        estudiantes.add(nombre)

        print("Calificación: ")
        val calificacion = readLine()!!.toDouble()

        calificaciones[nombre] = calificacion

        print("Ciudad: ")
        val ciudad = readLine()!!

        ciudades.add(ciudad)

        suma += calificacion

        if (calificacion >= 70) {
            aprobados++
        } else {
            reprobados++
        }
    }

    println()
    println("===== RESULTADOS =====")

    for (estudiante in estudiantes) {

        val calificacion = calificaciones[estudiante]

        if (calificacion != null) {

            if (calificacion >= 70) {
                println("$estudiante - $calificacion - APROBADO")
            } else {
                println("$estudiante - $calificacion - REPROBADO")
            }
        }
    }

    val promedio = suma / estudiantes.size

    println()
    println("Curso: $nombreCurso")
    println("Profesor: $nombreProfesor")
    println("Total estudiantes: ${estudiantes.size}")

    println()
    println("Lista de estudiantes:")

    for (estudiante in estudiantes) {
        println(estudiante)
    }

    println()
    println("Promedio general: $promedio")
    println("Aprobados: $aprobados")
    println("Reprobados: $reprobados")

    println()
    println("Ciudades registradas:")

    for (ciudad in ciudades) {
        println(ciudad)
    }

    println("Total de ciudades diferentes: ${ciudades.size}")
}