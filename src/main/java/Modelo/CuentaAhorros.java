/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author oeara
 */
public class CuentaAhorros extends Banco {
     public CuentaAhorros(String titular, String numeroCuenta, double saldo) {
        super(titular, numeroCuenta, saldo);}
     

    @Override
    public String toString() {
        return "Cuenta de Ahorros\n" +
               "Titular: " + titular + "\n" +
               "Número de cuenta: " + numeroCuenta + "\n" +
               "Saldo actual: $" + saldo;
    }
}

