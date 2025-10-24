/*
 * author: Alysson Guaman
 * Fecha y Versión: 23/10/2025 Versión: 1.0
 * Descripción: Implementamos una clase cuenta que va a tener los siguientes atributos: saldo (tipo float) se inicia en 0,
 * número de depositos (tipo entero), número de retiros (tipo entero), tasa anual (tipo float)
 */

public class Cuenta {
    // Atributo saldo
    protected float saldo;

    // Atributo número depositos
    protected int numeroDepositos = 0;

    // Atributo número de retiros
    protected int numeroRetiro = 0;

    // Atributo tasa anual
    protected float tasaAnual;

    // Atributo comisión Mensual
    protected float comisionMensual = 0;

    /*
     * Constructor de la clase Cuenta
     * @param saldo Parámetro que define el saldo de la cuenta
     * @param tasaAnual Parámetro que define la tasa anual de intereses de la cuenta
     */

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }

    /*
     * El metodo depositar recibe una cantidad de dinero a depositar y actualiza el saldo
     * @param cantidad Parámetro que deposita el usuario
     */

    public void depositar(float cantidad) {
        // Actualizar el saldo
        saldo = cantidad + saldo;

        // Actualizo el número de depositos
        numeroDepositos = numeroDepositos + 1;
    }

    /*
     * El metodo retirar actualiza el saldo y realiza una condición para verificar que el retiro no sea mayor al saldo actual
     * @param cantidad Parámetro de la cantidad de nuestro retiro
     */

    public void retirar(float cantidad) {
        // Hago una condición para verificar el saldo de la cuenta
        if (cantidad <= saldo) {
            // Actualizo el saldo
            saldo = saldo - cantidad;

            // Sumamos el número de retiro
            numeroRetiro = numeroRetiro + 1;
        } else {
            System.out.println("Saldo Insuficiente");
        }
    }

    /*
     * Metodo para el interes anual donde se calculará el interes mensual con el saldo
     */

    public void calcularInteres() {
        // Calcular la tasa mensual
        float tasaMensual = tasaAnual / 12;

        // Calcular el saldo con el interes mensual
        float interesMensual = saldo * (tasaMensual / 100);

        // Actualizar el saldo
        saldo = saldo + interesMensual;
    }

    /*
     * Metodo para generar el Extracto
     */

    public void extractoMensual() {
        saldo = saldo - comisionMensual;
        calcularInteres();
    }

    /*
     * Metodo para imprimir los datos de la cuenta
     */

    public void imprimir() {
        System.out.println("Saldo: $" + saldo);
        System.out.println("Comisión mensual: $" + comisionMensual);
        System.out.println("Número de transacciones: " + (numeroDepositos + numeroRetiro));
    }
}






