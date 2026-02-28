package com.example.ejercicios
import org.junit.Test
open class Animal(val nombre: String, val edad: Int) {

    open fun hacerSonido() {
        println("Sonido genérico.")
    }

    fun describirse() {
        println("Soy $nombre y tengo $edad años.")
    }
}

class Perro(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("¡Guau!")
    }
}

class Gato(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("¡Miau!")
    }
}

class Vaca(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("¡Mu!")
    }
}

class Ejercicio3Test {

    @Test
    fun ejecutarEjercicio3() {
        val perro = Perro("Rex", 3)
        val gato = Gato("Michi", 2)
        val vaca = Vaca("Lola", 5)

        perro.describirse()
        perro.hacerSonido()

        gato.describirse()
        gato.hacerSonido()

        vaca.describirse()
        vaca.hacerSonido()
    }
}