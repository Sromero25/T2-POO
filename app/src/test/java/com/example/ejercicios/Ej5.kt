package com.example.ejercicios
import org.junit.Test
abstract class Vehiculo(val marca: String, val velocidadMaxima: Int) {

    abstract fun tipoVehiculo(): String

    fun mostrarInfo() {
        println("${tipoVehiculo()}: $marca — Vel. máx: $velocidadMaxima km/h")
    }
}

class Auto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Auto"
}

class Moto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Moto"
}

class Camion(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Camion"
}

class Ejercicio5Test {

    @Test
    fun ejecutarEjercicio5() {
        val vehiculos: List<Vehiculo> = listOf(
            Auto("Toyota", 180),
            Moto("Honda", 220),
            Camion("Volvo", 120)
        )

        for (v in vehiculos) {
            v.mostrarInfo()
        }
    }
}