package com.example.ejercicios
import org.junit.Test
import kotlin.math.PI

interface Figura {
    fun calcularArea(): Double
    fun calcularPerimetro(): Double
}

class Rectangulo(val base: Double, val altura: Double) : Figura {

    override fun calcularArea() = base * altura

    override fun calcularPerimetro(): Double {
        return 2 * (base + altura)
    }
}

class Circulo(val radio: Double) : Figura {

    override fun calcularArea(): Double {
        return PI * radio * radio
    }

    override fun calcularPerimetro(): Double {
        return 2 * PI * radio
    }
}

class Ejercicio4Test {

    @Test
    fun ejecutarEjercicio4() {
        val rect = Rectangulo(5.0, 3.0)
        val circ = Circulo(4.0)

        println("Rectángulo - Área: %.2f, Perímetro: %.2f"
            .format(rect.calcularArea(), rect.calcularPerimetro()))

        println("Círculo - Área: %.2f, Perímetro: %.2f"
            .format(circ.calcularArea(), circ.calcularPerimetro()))
    }
}