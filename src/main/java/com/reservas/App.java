package com.reservas;

import com.reservas.entidades.Habitacion;
import com.reservas.negocio.HabitacionNegocio;

import javax.swing.table.DefaultTableModel;

public class App {
    public static void main(String[] args) {
        HabitacionNegocio negocio = new HabitacionNegocio();

        // Insertar datos de ejemplo
        negocio.insertar(new Habitacion(0, "101", "Simple", 120.0, true));
        negocio.insertar(new Habitacion(0, "102", "Doble", 180.0, true));
        negocio.insertar(new Habitacion(0, "201", "Suite", 300.0, false));

        // Mostrar tabla en consola
        DefaultTableModel modelo = negocio.listarTabla("");
        imprimirModelo(modelo);

        // Actualizar una habitación y volver a mostrar
        negocio.actualizar(new Habitacion(2, "102", "Doble", 190.0, false));
        System.out.println("\nTras actualizar la 102:\n");
        imprimirModelo(negocio.listarTabla(""));
    }

    private static void imprimirModelo(DefaultTableModel modelo) {
        // Encabezados
        for (int c = 0; c < modelo.getColumnCount(); c++) {
            System.out.print(modelo.getColumnName(c));
            System.out.print(c == modelo.getColumnCount() - 1 ? "\n" : "\t");
        }
        // Filas
        for (int r = 0; r < modelo.getRowCount(); r++) {
            for (int c = 0; c < modelo.getColumnCount(); c++) {
                Object val = modelo.getValueAt(r, c);
                System.out.print(val);
                System.out.print(c == modelo.getColumnCount() - 1 ? "\n" : "\t");
            }
        }
    }
}