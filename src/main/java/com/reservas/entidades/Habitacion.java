package com.reservas.entidades;

/**
 * Entidad Habitacion para el sistema de Reservas de Hotel.
 */
public class Habitacion {
    private int idHabitacion;
    private String numero;
    private String tipo;
    private double precio;
    private boolean estado; // true = disponible, false = ocupada/inactiva

    public Habitacion() {
    }

    public Habitacion(int idHabitacion, String numero, String tipo, double precio, boolean estado) {
        this.idHabitacion = idHabitacion;
        this.numero = numero;
        this.tipo = tipo;
        this.precio = precio;
        this.estado = estado;
    }

    public int getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdHabitacion(int idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Habitacion{" +
                "idHabitacion=" + idHabitacion +
                ", numero='" + numero + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                ", estado=" + estado +
                '}';
    }

    @Override
    public int hashCode() {
        int result = Integer.hashCode(idHabitacion);
        result = 31 * result + (numero == null ? 0 : numero.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Habitacion other = (Habitacion) obj;
        // Consideramos igualdad por id o por numero
        if (this.idHabitacion != 0 && other.idHabitacion != 0) {
            return this.idHabitacion == other.idHabitacion;
        }
        return numero != null && numero.equalsIgnoreCase(other.numero);
    }
}