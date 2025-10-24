/*
 * Author: Alysson Guaman
 * Fecha y Versión: 23/10/2025 Versión 1.0
 * Descripción: Esta clase denominada CuentaAhorros modela una cuenta de ahorros que es una
 * subclase de Cuenta. Tiene un nuevo atributo
 * */

public class CuentaAhorro extends Cuenta {
    // Atributo que identifica si una cuenta está activa, lo esta si su saldo es superior a 10 dolares
    private boolean activa;

    /*
     * Constructor de la clase Cuenta Ahorros
     * @param saldo Parámetro que define el saldo de la cuenta de ahorros
     * @param tasa Parámetro que define la tasa anual de interés de la cuenta de ahorros
     * */

    public CuentaAhorro(float saldo, float tasa) {
        super(saldo, tasa);
        if(saldo < 10) {
            activa = false;
        }else{
            activa = true;
        }
    }

    /*
     * Metodo que recibe una cantidad de dinero al consignar o depositar y actualiza el saldo de la cuenta
     * @param cantidad Parámetro que define la cantidad a consignar en una cuenta de ahorros
     * */

    public void depositar(float cantidad) {
        if (activa){
            super.depositar(cantidad);
        }
    }

    /*
     * Metodo que recibe una cantida de dinero a retirar y actualiza el saldo de la cuenta
     * @param saldo Parámetro que define la catidad a retirar de uan cuenta de ahorros
     * */

    public void retirar(float cantidad) {
        if (activa) {
            super.retirar(cantidad);
        }
    }

    /*
     * Metodo que genera el extracto mensual de una cuenta de ahorros
     * */

    public void extractoMensual(){
        if(numeroRetiro > 4) {
            comisionMensual += (numeroRetiro - 4) * 1000;
        }
        super.extractoMensual();
        if(saldo < 10) {
            activa = false;
        }
    }

    /*
     * Metodo que muestra en pantalla los datos de una cuenta de ahorros
     * */

    public void imprimir() {
        System.out.println("Saldo = $ " + saldo);
        System.out.println("Comisión Mensual = $ " + comisionMensual);
        System.out.println("Número de Transacciones: " + (numeroDepositos + numeroRetiro));
        System.out.println("Cuenta activa: " + activa);
        System.out.println();
    }
}



