/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casoprogramado2;

import javax.swing.JOptionPane;

/**
 * 
 * @author aless
 */
public class Hotel {
    private Habitaciones[][] matrizHabitaciones;
    private int pisos;
    private int habitacionesPorPiso;

    public Hotel(int pisos, int habitacionesPorPiso) {
        this.pisos = pisos;
        this.habitacionesPorPiso = habitacionesPorPiso;
        this.matrizHabitaciones = new Habitaciones[pisos][habitacionesPorPiso];
    }

    public void cargarHabitaciones() {
        // Piso 1
        matrizHabitaciones[0][0] = new Habitaciones(101, "Simple", 30.0, "Libre");
        matrizHabitaciones[0][1] = new Habitaciones(102, "Doble", 30.0, "Libre");
        matrizHabitaciones[0][2] = new Habitaciones(103, "Simple", 30.0, "Libre");
        matrizHabitaciones[0][3] = new Habitaciones(104, "Doble", 30.0, "Libre");
        matrizHabitaciones[0][4] = new Habitaciones(105, "Simple", 40.0, "Sucia");

        // Piso 2
        matrizHabitaciones[1][0] = new Habitaciones(201, "Simple", 40.0, "Libre");
        matrizHabitaciones[1][1] = new Habitaciones(202, "Doble", 40.0, "Libre");
        matrizHabitaciones[1][2] = new Habitaciones(203, "Simple", 40.0, "Libre");
        matrizHabitaciones[1][3] = new Habitaciones(204, "Doble", 40.0, "Libre");
        matrizHabitaciones[1][4] = new Habitaciones(205, "Simple", 40.0, "Sucia");

        // Piso 3
        matrizHabitaciones[2][0] = new Habitaciones(301, "Doble", 50.0, "Sucia");
        matrizHabitaciones[2][1] = new Habitaciones(302, "Doble", 60.0, "Libre");
        matrizHabitaciones[2][2] = new Habitaciones(303, "Simple", 40.0, "Libre");
        matrizHabitaciones[2][3] = new Habitaciones(304, "Doble", 30.0, "Libre");
        matrizHabitaciones[2][4] = new Habitaciones(305, "Simple", 40.0, "Sucia");

        // Piso 4
        matrizHabitaciones[3][0] = new Habitaciones(401, "Simple", 50.0, "Ocupada");
        matrizHabitaciones[3][1] = new Habitaciones(402, "Doble", 60.0, "Libre");
        matrizHabitaciones[3][2] = new Habitaciones(403, "Simple", 40.0, "Libre");
        matrizHabitaciones[3][3] = new Habitaciones(404, "Doble", 40.0, "Libre");
        matrizHabitaciones[3][4] = new Habitaciones(405, "Simple", 40.0, "Sucia");

        // Piso 5
        matrizHabitaciones[4][0] = new Habitaciones(501, "Simple", 50.0, "Libre");
        matrizHabitaciones[4][1] = new Habitaciones(502, "Doble", 60.0, "Libre");
        matrizHabitaciones[4][2] = new Habitaciones(503, "Simple", 40.0, "Libre");
        matrizHabitaciones[4][3] = new Habitaciones(504, "Doble", 40.0, "Libre");
        matrizHabitaciones[4][4] = new Habitaciones(505, "Simple", 40.0, "Sucia");
    }

    public void mostrarHabitaciones() {
        String resultado = "=== ESTADO DEL HOTEL ===\n";
        for (int i = pisos - 1; i >= 0; i--) {
            resultado += "\n--- Piso " + (i + 1) + " ---\n";
            for (int j = 0; j < habitacionesPorPiso; j++) {
                if (matrizHabitaciones[i][j] != null) {
                    resultado += matrizHabitaciones[i][j].toString() + "\n";
                }
            }
        }
        JOptionPane.showMessageDialog(null, resultado);
    }

    public void modificarHabitacion() {
        String inputNum = JOptionPane.showInputDialog("Número de habitación a modificar:");
        if (inputNum == null) {
            return;
        }
        int numero = Integer.parseInt(inputNum);
        Habitaciones hab = buscarHabitacion(numero);

        if (hab == null) {
            JOptionPane.showMessageDialog(null, "No existe esa Habitación.");
            return;
        }

        String nuevoTipo = JOptionPane.showInputDialog("Nuevo tipo (Simple/Doble):", hab.getTipo());
        if (nuevoTipo == null) {
            return;
        }

        String inputPrecio = JOptionPane.showInputDialog("Nuevo precio por noche:", hab.getPrecio());
        if (inputPrecio == null) {
            return;
        }
        double nuevoPrecio = Double.parseDouble(inputPrecio);

        if (nuevoPrecio <= 0) {
            JOptionPane.showMessageDialog(null, "El precio debe ser mayor a 0.");
            return;
        }

        String nuevoEstado = JOptionPane.showInputDialog("Nuevo estado (Libre/Ocupada/Sucia):", hab.getEstado());
        if (nuevoEstado == null) {
            return;
        }

        hab.setTipo(nuevoTipo);
        hab.setPrecio(nuevoPrecio);
        hab.setEstado(nuevoEstado);

        JOptionPane.showMessageDialog(null, "Habitación " + numero + " modificada con éxito.");
    }

    private Habitaciones buscarHabitacion(int numero) {
        for (int i = 0; i < pisos; i++) {
            for (int j = 0; j < habitacionesPorPiso; j++) {
                if (matrizHabitaciones[i][j] != null && matrizHabitaciones[i][j].getNumero() == numero) {
                    return matrizHabitaciones[i][j];
                }
            }
        }
        return null;
    }

    public void generarResumen() {
        int libres = 0;
        int ocupadas = 0;
        int sucias = 0;
        double ganancia = 0.0;
        int totalHabitaciones = pisos * habitacionesPorPiso;

        for (int i = 0; i < pisos; i++) {
            for (int j = 0; j < habitacionesPorPiso; j++) {
                Habitaciones hab = matrizHabitaciones[i][j];
                if (hab != null) {
                    if (hab.getEstado().equalsIgnoreCase("Libre")) {
                        libres++;
                    } else if (hab.getEstado().equalsIgnoreCase("Ocupada")) {
                        ocupadas++;
                        ganancia += hab.getPrecio();
                    } else if (hab.getEstado().equalsIgnoreCase("Sucia")) {
                        sucias++;
                    }
                }
            }
        }

        double porcenLibres = ((double) libres / totalHabitaciones) * 100;
        double porcenOcupadas = ((double) ocupadas / totalHabitaciones) * 100;
        double porcenSucias = ((double) sucias / totalHabitaciones) * 100;

        String reporte = "--- RESUMEN ---\n"
                + "Total de habitaciones: " + totalHabitaciones + "\n\n"
                + "Habitaciones Libres: " + libres + " (%" + porcenLibres + "\n"
                + "Habitaciones Ocupadas: " + ocupadas + " (%" + porcenOcupadas + "\n"
                + "Habitaciones Sucias: " + sucias + " (%"+ porcenSucias + "\n\n"
                + "Ganancia actual del hotel: $" + "%" + ganancia;

        JOptionPane.showMessageDialog(null, reporte);
    }

    public Habitaciones[][] getMatrizHabitaciones() {
        return matrizHabitaciones;
    }

    public void setMatrizHabitaciones(Habitaciones[][] matrizHabitaciones) {
        this.matrizHabitaciones = matrizHabitaciones;
    }

    public int getPisos() {
        return pisos;
    }

    public void setPisos(int pisos) {
        this.pisos = pisos;
    }

    public int getHabitacionesPorPiso() {
        return habitacionesPorPiso;
    }

    public void setHabitacionesPorPiso(int habitacionesPorPiso) {
        this.habitacionesPorPiso = habitacionesPorPiso;
    }
    
    
}