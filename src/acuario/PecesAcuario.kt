package acuario

// Clase abstracta
abstract class Pez {
    abstract val color: String
}

// Interfaz
interface AccionPez {
    fun comer()
}

// Clase Tiburon
class Tiburon : Pez(), AccionPez {
    override val color: String = "gris"
    override fun comer() {
        println("cazar y comer peces")
    }
}

// Clase PezPayaso
class PezPayaso : Pez(), AccionPez {
    override val color: String = "dorado"
    override fun comer() {
        println("comer algas")
    }
}
