package com.example.ejercicios
import org.junit.Test
class CuentaBancaria(val titular: String) {
    var saldo: Double = 0.0

    fun depositar(cantidad: Double) {
        saldo += cantidad
        println("Nuevo saldo: $saldo")
    }

    fun retirar(cantidad: Double) {
        if (cantidad <= saldo) {
            saldo -= cantidad
            println("Retiro exitoso. Saldo actual: $saldo")
        } else {
            println("Fondos insuficientes.")
        }
    }

    fun mostrarSaldo() {
        println("Saldo actual de $titular: $saldo")
    }
}

class Ejercicio2Test {

    @Test
    fun ejecutarEjercicio2() {
        val cuenta = CuentaBancaria("María García")

        cuenta.depositar(1000.0)
        cuenta.retirar(400.0)
        cuenta.retirar(800.0)
        cuenta.mostrarSaldo()
    }
}