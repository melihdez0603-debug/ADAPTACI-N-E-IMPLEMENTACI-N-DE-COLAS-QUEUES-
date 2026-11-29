package com.uthh.edd.unidad2.colas;

/**
 * Nodo generico utilizado por {@link ColaDinamica} para almacenar elementos en orden FIFO.
 *
 * @param <T> Tipo de dato del nodo.
 * @author melih
 */
public class NodoCola<T> {

    private T dato;
    private NodoCola<T> siguiente;

    /**
     * Crea un nodo vacio.
     */
    public NodoCola() {
        this.dato = null;
        this.siguiente = null;
    }

    /**
     * Crea un nodo con el valor indicado.
     *
     * @param dato Valor almacenado en el nodo.
     */
    public NodoCola(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /**
     * Obtiene el valor del nodo.
     *
     * @return Dato almacenado.
     */
    public T getDato() {
        return dato;
    }

    /**
     * Asigna un nuevo valor al nodo.
     *
     * @param dato Nuevo dato del nodo.
     */
    public void setDato(T dato) {
        this.dato = dato;
    }

    /**
     * Obtiene la referencia al siguiente nodo.
     *
     * @return Siguiente nodo en la cola.
     */
    public NodoCola<T> getSiguiente() {
        return siguiente;
    }

    /**
     * Asigna la referencia al siguiente nodo.
     *
     * @param siguiente Nuevo siguiente nodo.
     */
    public void setSiguiente(NodoCola<T> siguiente) {
        this.siguiente = siguiente;
    }
}