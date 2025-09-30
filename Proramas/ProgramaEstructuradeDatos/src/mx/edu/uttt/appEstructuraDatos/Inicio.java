package mx.edu.uttt.appEstructuraDatos;

import javax.swing.*;

public class Inicio {
    public static void main(String[] args) {
        iniciar();

    }
    public static void iniciar() {
        String opcion = "";
        boolean sentinel = true;
        do {
            opcion = JOptionPane.showInputDialog(Menus.obtenerMenuPrincipal());
            switch (opcion) {
                case "1":
                    JOptionPane.showInputDialog(null, "opcion 1");
                    break;
                case "2":
                    JOptionPane.showInputDialog(null, "opcion 2");
                    break;
                case "3":
                    JOptionPane.showInputDialog(null, "opcion 3");
                    break;
                case "4":
                    JOptionPane.showInputDialog(null, "opcion 4");
                    break;
                case "5":
                    JOptionPane.showInputDialog(null, "opcion 5");
                    break;
                case "6":
                    JOptionPane.showInputDialog(null, "opcion 6");
                    break;
                default:
                    JOptionPane.showInputDialog(null, "Valor no valido");
            }
        }
        while (sentinel);
    }
}