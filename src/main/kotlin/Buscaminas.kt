class Celda {
    var mina = false
    var abierta = false
    var bandera = false
    var vecinas = 0
}


class Buscaminas(val filas: Int, val columnas: Int, val minas: Int) {

    private val tablero = Array(filas) { Array(columnas) { Celda() } }
    private var muerto = false

    init {
        if (filas < 1 || columnas < 1)
            throw IllegalArgumentException("Las filas y columnas tienen que ser mayor que 0")
        if (minas >= filas * columnas)
            throw IllegalArgumentException("Hay mas minas que celdas")

        ponerminas()
        contarvecinas()
    }


    private fun ponerminas() {
        var puestas = 0
        while (puestas < minas) {
            val f = (0 until filas).random()
            val c = (0 until columnas).random()
            if (!tablero[f][c].mina) {
                tablero[f][c].mina = true
                puestas++
            }
        }
    }

    private fun contarvecinas() {
        for (f in 0 until filas) {
            for (c in 0 until columnas) {
                if (tablero[f][c].mina) continue
                var total = 0
                for (j in f - 1..f + 1) {
                    for (k in c - 1..c + 1) {
                        if (j in 0 until filas && k in 0 until columnas) {
                            if (j == f && k == c) continue
                            if (tablero[j][k].mina) total++
                        }
                    }
                }
                tablero[f][c].vecinas = total
            }
        }
    }

    private fun abrir(f: Int, c: Int) {
        if (f !in 0 until filas || c !in 0 until columnas) return
        val celda = tablero[f][c]
        if (celda.abierta || celda.bandera) return

        celda.abierta = true

        if (celda.vecinas > 0) return

        for (df in -1..1)
            for (dc in -1..1)
                abrir(f + df, c + dc)
    }


    fun destapar(f: Int, c: Int) {
        val celda = tablero[f][c]
        if (celda.abierta || celda.bandera) return

        if (celda.mina) {
            celda.abierta = true
            muerto = true
            return
        }

        abrir(f, c)
    }

    fun bandera(f: Int, c: Int) {
        val celda = tablero[f][c]
        if (!celda.abierta)
            celda.bandera = !celda.bandera
    }

    fun celda(f: Int, c: Int): Celda {
        val cel = tablero[f][c]
        return Celda().also {
            it.mina = cel.mina
            it.abierta = cel.abierta
            it.bandera = cel.bandera
            it.vecinas = cel.vecinas
        }
    }

    fun ganado(): Boolean {
        for (f in 0 until filas)
            for (c in 0 until columnas)
                if (!tablero[f][c].mina && !tablero[f][c].abierta) return false
        return !muerto
    }

    fun perdido() = muerto

    fun terminado() = ganado() || perdido()
}
