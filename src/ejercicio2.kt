class Semaforo {

    private var color: String = ""

    fun cambiarColor(cambiarColor: String) {
        color = cambiarColor
    }

    fun mostrarColor(): String {
        return color
    }
}

fun main() {
    val semaforo = Semaforo()

    semaforo.cambiarColor("verde")
    println(semaforo.mostrarColor())

    semaforo.cambiarColor("amarillo")
    println(semaforo.mostrarColor())

    semaforo.cambiarColor("rojo")
    println(semaforo.mostrarColor())
}