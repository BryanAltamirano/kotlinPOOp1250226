class Reproductor{

    var cancion: String = ""
    var reproduciendo: Boolean = false

    fun reproducir(nomCancion: String) {
        cancion = nomCancion
        reproduciendo = true
    }

    fun pausar() {
        reproduciendo = false
    }

    fun estado(): String {
        return if (reproduciendo)
            "Reproduciendo $cancion"
        else
            "Pausado"
    }
}

fun main() {
    val rep = Reproductor()

    rep.reproducir("Imagine")
    println(rep.estado())
    rep.pausar()
    println(rep.estado())
}