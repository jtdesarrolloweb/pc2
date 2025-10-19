package com.reservas.interfaces;

import java.util.List;

/**
 * Interfaz CRUD simple genérica.
 */
public interface CrudSimpleInterface<T> {
    List<T> listar(String texto);
    boolean insertar(T obj);
    boolean actualizar(T obj);
    boolean eliminar(T obj);
}