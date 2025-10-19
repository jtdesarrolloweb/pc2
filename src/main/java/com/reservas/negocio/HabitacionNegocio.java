package com.reservas.negocio;

import com.reservas.datos.HabitacionDAO;
import com.reservas.entidades.Habitacion;

import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * Capa de negocio para Habitacion.
 * Devuelve DefaultTableModel para facilitar su uso en UIs Swing.
 */
public class HabitacionNegocio {

    private final HabitacionDAO dao;

    public HabitacionNegocio() {
        this.dao = new HabitacionDAO();
    }

    /**
     * Lista habitaciones y las presenta en un DefaultTableModel.
     */
    public DefaultTableModel listarTabla(String texto) {
        String[] columnas = {"ID", "Numero", "Tipo", "Precio", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                switch (columnIndex) {
                    case 0: return Integer.class;
                    case 3: return Double.class;
                    case 4: return Boolean.class;
                    default: return String.class;
                }
            }
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        List<Habitacion> lista = dao.listar(texto);
        for (Habitacion h : lista) {
            Object[] fila = new Object[]{
                    h.getIdHabitacion(),
                    h.getNumero(),
                    h.getTipo(),
                    h.getPrecio(),
                    h.isEstado()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }

    public boolean insertar(Habitacion h) { return dao.insertar(h); }

    public boolean actualizar(Habitacion h) { return dao.actualizar(h); }

    public boolean eliminar(Habitacion h) { return dao.eliminar(h); }

    public boolean existeNumero(String numero) { return dao.existe(numero); }
}