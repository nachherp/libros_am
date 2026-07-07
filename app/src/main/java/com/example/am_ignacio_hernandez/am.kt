package com.example.am_ignacio_hernandez

fun main() {
    val titulos = mutableListOf<String>()
    val autores = mutableListOf<String>()
    val cantidades = mutableListOf<Int>()
    var opcion = 0

    while (opcion != 5) {
        print("""
            ========= BIBLIOTECA ESCOLAR =========
            1. registrar libro
            2. registrar prestamo
            3. consultar libro
            4. mostrar estadisticas
            5. salir
            seleccione una opcion: 
        """.trimIndent())

        try {
            opcion = readln().toInt()
        } catch (excepcion: Exception) {
            opcion = 0
        }

        if (opcion == 1) {
            registrarLibro(titulos, autores, cantidades)
        } else if (opcion == 2) {
            registrarPrestamo(titulos, cantidades)
        } else if (opcion == 3) {
            consultarLibro(titulos, autores, cantidades)
        } else if (opcion == 4) {
            mostrarEstadisticas(titulos, cantidades)
        } else if (opcion == 5) {
            println("finalizando programa...")
        } else {
            println("opción invalida.")
        }
    }
}

fun buscarIndice(titulos: MutableList<String>, titulo: String): Int {
    for (i in 0 until titulos.size) {
        if (titulos[i].lowercase() == titulo.lowercase()) {
            return i
        }
    }
    return -1
}

fun registrarLibro(titulos: MutableList<String>, autores: MutableList<String>, cantidades: MutableList<Int>) {
    var titulo = ""
    while (titulo == "") {
        print("ingrese el titulo del libro: ")
        titulo = readln().trim()
        if (titulo == "") {
            println("el titulo no puede estar vacio.")
        }
    }

    val indice = buscarIndice(titulos, titulo)
    if (indice != -1) {
        println("el libro ya está registrado.")
        return
    }

    var autor = ""
    while (autor == "") {
        print("ingrese el autor: ")
        autor = readln().trim()
        if (autor == "") {
            println("el autor no puede ser vacio.")
        }
    }

    var cantidad = 0
    while (cantidad <= 0) {
        print("ingrese la cantidad (mayor a cero): ")
        try {
            cantidad = readln().toInt()
        } catch (excepcion: Exception) {
            cantidad = 0
        }

        if (cantidad <= 0) {
            println("La cantidad debe ser mayor que cero.")
        }
    }

    titulos.add(titulo)
    autores.add(autor)
    cantidades.add(cantidad)
    println("libro registrado exitosamente.")
}

fun registrarPrestamo(titulos: MutableList<String>, cantidades: MutableList<Int>) {
    print("ingrese el nombre del libro a prestar: ")
    val titulo = readln().trim()

    val indice = buscarIndice(titulos, titulo)
    if (indice == -1) {
        println("El libro no existe.")
        return
    }

    var cantidadsolicitada = 0
    while (cantidadsolicitada <= 0) {
        print("ingrese la cantidad de libros solicitados: ")
        try {
            cantidadsolicitada = readln().toInt()
        } catch (excepcion: Exception) {
            cantidadsolicitada = 0
        }

        if (cantidadsolicitada <= 0) {
            println("La cantidad solicitada debe ser mayor que cero.")
        }
    }

    if (cantidadsolicitada > cantidades[indice]) {
        println("error: no puede prestar mas libros de los disponibles. Disponibles: ${cantidades[indice]}")
    } else {
        cantidades[indice] = cantidades[indice] - cantidadsolicitada
        println("préstamo registrado correctamente.")
    }
}

fun consultarLibro(titulos: MutableList<String>, autores: MutableList<String>, cantidades: MutableList<Int>) {
    print("ingrese el título del libro a consultar: ")
    val titulo = readln().trim()

    val indice = buscarIndice(titulos, titulo)
    if (indice == -1) {
        println("el libro no existe.")
        return
    }

    val cantidad = cantidades[indice]
    var estado = ""

    if (cantidad == 0) {
        estado = "agotado"
    } else if (cantidad == 1 || cantidad == 2) {
        estado = "pocas existencias"
    } else {
        estado = "disponible"
    }

    println("""
        título: ${titulos[indice]}
        autor: ${autores[indice]}
        ejemplares disponibles: $cantidad
        estado: $estado
    """.trimIndent())
}

fun mostrarEstadisticas(titulos: MutableList<String>, cantidades: MutableList<Int>) {
    val totallibros = titulos.size
    if (totallibros == 0) {
        println("no hay libros para mostrar estadísticas.")
        return
    }

    var totalejemplares = 0
    var maxejemplares = -1
    var minejemplares = 123456789
    var libromax = ""
    var libromin = ""
    var librosagotados = 0
    var librosdisponibles = 0

    for (i in 0 until totallibros) {
        val cant = cantidades[i]
        val tit = titulos[i]

        totalejemplares = totalejemplares + cant

        if (cant > maxejemplares) {
            maxejemplares = cant
            libromax = tit
        }

        if (cant < minejemplares) {
            minejemplares = cant
            libromin = tit
        }

        if (cant == 0) {
            librosagotados = librosagotados + 1
        } else {
            librosdisponibles = librosdisponibles + 1
        }
    }

    val promedio = totalejemplares.toDouble() / totallibros

    println("""
        total de libros registrados: $totallibros
        total de ejemplares disponibles: $totalejemplares
        promedio de ejemplares por libro: $promedio
        libro con mayor cantidad de ejemplares: $libromax ($maxejemplares)
        libro con menor cantidad de ejemplares: $libromin ($minejemplares)
        cantidad de libros agotados: $librosagotados
        cantidad de libros disponibles: $librosdisponibles
    """.trimIndent())
}