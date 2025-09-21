package co.edu.uniquindio.poo.app;

import co.edu.uniquindio.poo.Cuenta.*;


import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        // Preguntar qué tipo de cuenta desea crear
        String[] opciones = {"Cuenta de Ahorros", "Cuenta Corriente"};
        String tipoCuenta = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el tipo de cuenta:",
                "Banco UQ",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (tipoCuenta.equals("Cuenta de Ahorros")) {
            CuentaDeAhorros cuenta = new CuentaDeAhorros(0, 0, 0, 0.02f, 0, true, 0);

            cuenta.consignarDinero();
            cuenta.retirarDinero();

            JOptionPane.showMessageDialog(null, cuenta.toString());

        } else {
            CuentaCorriente cuenta = new CuentaCorriente(0, 0, 0, 0.02f, 0, 0);

            cuenta.consignarDinero();
            cuenta.retirarDinero();

            cuenta.mostrarMensaje();
        }
    }
}
