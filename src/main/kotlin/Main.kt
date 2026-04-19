fun main() {
    print("Filas: ")
    val filas = readLine()!!.toInt()
    print("Columnas: ")
    val columnas = readLine()!!.toInt()
    print("Minas: ")
    val minas = readLine()!!.toInt()
    val juego: Buscaminas
    try {
        juego = Buscaminas(filas, columnas, minas)
    } catch (e: IllegalArgumentException) {
        println("Error: ${e.message}")
        return
    }
    while (!juego.terminado()) {
        pintartablero(juego, false)
        print("Accion (D=destapar, B=bandera): ")
        val accion = readLine()!!.trim().uppercase()
        print("Fila: ")
        val f = readLine()!!.toInt()
        print("Columna: ")
        val c = readLine()!!.toInt()
        if (accion == "D") juego.destapar(f, c)
        else if (accion == "B") juego.bandera(f, c)
    }
    pintartablero(juego, true)
    if (juego.ganado()) println("Has ganado!")
    else println("Has perdido, era una mina.")
}

fun pintartablero(juego: Buscaminas, revelar: Boolean) {
    println()
    for (f in 0 until juego.filas) {
        for (c in 0 until juego.columnas) {
            val celda = juego.celda(f, c)
            val pintar = when {
                revelar && celda.mina -> "*"
                celda.abierta && celda.mina -> "*"
                celda.abierta -> celda.vecinas.toString()
                celda.bandera -> "F"
                else -> "?"
            }
            print("$pintar ")
        }
        println()
    }
    println()
}
