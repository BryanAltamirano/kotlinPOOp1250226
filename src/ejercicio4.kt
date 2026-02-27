class Termometro {

    var temperatura: Double = 0.0

    fun subirTemp(grados: Double) {
        temperatura += grados
    }

    fun bajarTemp(grados: Double) {
        temperatura -= grados
    }

    fun mostrarTemp(): Double {
        return temperatura
    }
}
fun main() {
    val t = Termometro()

    t.subirTemp(5.0)
    t.bajarTemp(2.0)
    println(t.mostrarTemp())

    t.subirTemp(5.0)
    println(t.mostrarTemp())
}