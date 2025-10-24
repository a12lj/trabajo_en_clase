/*
 * Author: Alysson Guaman
 * Fecha y Versión: 23/10/2025 Versión: 1.0
 * Descripción: Esta clase denominada CuentaCorriente modela una cuenta bancaria que es una
 * subclase de Cuenta. Tiene un nuevo atributo: sobregiro
 * */

public class CuentaCorriente extends Cuenta {
    float sobregiro;

    /*
     * Constructor de la clase CuentaCorriente
     * @param saldo Parámetro que define el saldo de la cuenta corriente
     * @param tasa Parámetro que define la tasa anual de interes de la cuenta corriente
     * */

    public CuentaCorriente(float saldo, float tasa) {
        super(saldo, tasa);
        sobregiro = 0;
    }

    /*
     * Metodo para retirar dinero y calcular el sobregiro
     * @param cantidad Parámetro que define la cantidad de dinero a retirar
     * */

    public void retirar(float cantidad) {
        float resultado = saldo - cantidad;
        if (resultado <= 0) {
            sobregiro = sobregiro - resultado;
            saldo = 0;
        }else{
            super.retirar(cantidad);
        }
    }

    /*
     * Metodo para depositar dinero y calcular el sobregiro
     * @param cantidad Parámetro que define la cantidad de dinero que se deposita
     * */

    public void depositar(float cantidad) {
        float residuo = sobregiro - cantidad;
        if (sobregiro > 0) {
            if (residuo > 0) {
                sobregiro = 0;
                saldo = residuo;
            }else{
                sobregiro =- residuo;
                saldo = 0;
            }
        }else{
            super.depositar(cantidad);
        }
    }

    /*
     * Metodo para imprimir los resultados
     * */

    public void imprimir() {
        System.out.println("Saldo: $ " + saldo);
        System.out.println("Cargo mensual: $ " + comisionMensual);
        System.out.println("Númerod de Transacciones: " + (numeroDepositos + numeroRetiro));
        System.out.println("Valor de sobregiros = $ " + sobregiro);
        System.out.println();
    }
}
