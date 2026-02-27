class Lampara {
    var encendida: Boolean = false

    fun encender() {
        encendida = true
    }
    fun apagar() {
        encendida = false
    }

    fun estado(): String {
        return if (encendida) "Encendida"
        else "Apagada"
    }
}

fun main() {
    val lampara = Lampara()
    println(lampara.estado()) // Apagada

    lampara.encender()
    println(lampara.estado()) // Encendida

    lampara.apagar()
    println(lampara.estado()) // Apagada
}