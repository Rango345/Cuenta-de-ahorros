/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import javax.swing.JOptionPane;
import Modelo.CuentaAhorros;
import Modelo.Banco;

/**
 *
 * @author oeara
 */
public class Menu {
         private CuentaAhorros cuenta;

    public void iniciar() {
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "MENÚ PRINCIPAL\n" +
                "1. Crear cuenta de ahorros\n" +
                "2. Consignar dinero\n" +
                "3. Retirar dinero\n" +
                "4. Mostrar cuenta\n" +
                "5. Salir\n\n" +
                "Seleccione una opción:"
            ));

            switch (opcion) {
                case 1:
                    crearCuenta();
                    break;
                case 2:
                    consignar();
                    break;
                case 3:
                    retirar();
                    break;
                case 4:
                    mostrarCuenta();
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
                    break;
            }
        } while (opcion != 5);
    }

    private void crearCuenta() {
        String titular = JOptionPane.showInputDialog("Ingrese el nombre del titular:");
        String numero = JOptionPane.showInputDialog("Ingrese el número de cuenta:");
        double saldo = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el saldo inicial:"));

        cuenta = new CuentaAhorros(titular, numero, saldo);
        JOptionPane.showMessageDialog(null, "Cuenta de ahorros creada correctamente.");
    }

    private void consignar() {
        if (cuenta == null) {
            JOptionPane.showMessageDialog(null, "Primero debe crear una cuenta.");
            return;
        }

        double monto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto a consignar:"));
        String descripcion = JOptionPane.showInputDialog("Ingrese una descripción (opcional):");

        if (descripcion.isEmpty()) {
            
            cuenta.setSaldo(cuenta.getSaldo() + monto);
            JOptionPane.showMessageDialog(null, "Consignación de $" + monto + " exitosa.\nNuevo saldo: $" + cuenta.getSaldo());
        } else {
            
            cuenta.setSaldo(cuenta.getSaldo() + monto);
            JOptionPane.showMessageDialog(null, "Consignación de $" + monto + " realizada.\n" +
                                              "Descripción: " + descripcion + "\nNuevo saldo: $" + cuenta.getSaldo());
        }
    }

    private void retirar() {
        if (cuenta == null) {
            JOptionPane.showMessageDialog(null, "Primero debe crear una cuenta.");
            return;
        }

        double monto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto a retirar:"));

        if (monto <= cuenta.getSaldo()) {
            cuenta.setSaldo(cuenta.getSaldo() - monto);
            JOptionPane.showMessageDialog(null, "Retiro exitoso.\nNuevo saldo: $" + cuenta.getSaldo());
        } else {
            JOptionPane.showMessageDialog(null, "Fondos insuficientes.");
        }
    }

    private void mostrarCuenta() {
        if (cuenta == null) {
            JOptionPane.showMessageDialog(null, "No hay cuenta registrada.");
        } else {
            JOptionPane.showMessageDialog(null, cuenta.toString());
        }
    }
    
        public static void main(String[] args) {
        Menu menu = new Menu();
        menu.iniciar();
    }
}
