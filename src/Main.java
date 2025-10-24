//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float saldo, tasa;
        int tipoCuenta;
        Cuenta cuenta = null;

        System.out.println("===== SISTEMA BANCARIO =====");
        System.out.println("Seleccione el tipo de cuenta:");
        System.out.println("1. Cuenta de Ahorros");
        System.out.println("2. Cuenta Corriente");
        System.out.print("Opción: ");
        tipoCuenta = sc.nextInt();

        System.out.print("\nIngrese el saldo inicial: $");
        saldo = sc.nextFloat();

        System.out.print("Ingrese el porcentaje de la tasa de interés anual: ");
        tasa = sc.nextFloat();

        switch (tipoCuenta) {
            case 1:
                cuenta = new CuentaAhorro(saldo, tasa);
                System.out.println("\n===== CUENTA DE AHORROS =====");
                break;
            case 2:
                cuenta = new CuentaCorriente(saldo, tasa);
                System.out.println("\n===== CUENTA CORRIENTE =====");
                break;
            default:
                System.out.println("Opción no válida. Saliendo...");
                System.exit(0);
        }

        int opcion;
        do {
            System.out.println("\n===== MENÚ DE OPERACIONES =====");
            System.out.println("1. Depositar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Generar extracto mensual");
            System.out.println("4. Mostrar información de la cuenta");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el valor a depositar: $");
                    float cantidadDepositar = sc.nextFloat();
                    cuenta.depositar(cantidadDepositar);
                    break;
                case 2:
                    System.out.print("Ingrese la cantidad a retirar: $");
                    float cantidadRetirar = sc.nextFloat();
                    cuenta.retirar(cantidadRetirar);
                    break;
                case 3:
                    cuenta.extractoMensual();
                    System.out.println("Extracto mensual generado correctamente.");
                    break;
                case 4:
                    cuenta.imprimir();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema... ¡Gracias por usar nuestro banco!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }

        } while (opcion != 5);

    }
}
