package run;

import models.CuentaBancaria;

public class Main {
    public static void main(String[] args) {
        // Crear cuenta con constructor con parámetros
        CuentaBancaria cuenta1 = new CuentaBancaria("Emma", 300.0);

        System.out.println(cuenta1.descripcion());

        // Depositar dinero
        cuenta1.depositar(100);

        // Retirar dinero
        cuenta1.retirar(50);

        // Intentar retirar más de lo que hay
        cuenta1.retirar(800);
    }
}