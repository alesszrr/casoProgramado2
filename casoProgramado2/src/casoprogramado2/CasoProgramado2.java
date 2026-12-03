/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casoprogramado2;

import javax.swing.JOptionPane;

/**
 *
 * 
 * @author aless
 */
public class CasoProgramado2 {

    public static void main(String[] args) {
        Hotel hotel = new Hotel(5, 5);
        hotel.cargarHabitaciones();

        int opcion = 0;
        do {
            String entrada = JOptionPane.showInputDialog(
                    "--- MENÚ ---\n"
                    + "1. Ver habitaciones\n"
                    + "2. Modificar habitación\n"
                    + "3. Resumen\n"
                    + "4. Salir\n\n"
                    + "Seleccione una opción:");

            if (entrada == null) {
                break;
            }

            opcion = Integer.parseInt(entrada);

            switch (opcion) {
                case 1:
                    hotel.mostrarHabitaciones();
                    break;
                case 2:
                    hotel.modificarHabitacion();
                    break;
                case 3:
                    hotel.generarResumen();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "¡Hasta luego!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida. Ingrese un número del 1 al 4.");
            }
        } while (opcion != 4);
    }
}
