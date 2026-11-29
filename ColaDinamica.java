package com.uthh.edd.unidad2.colas;

/**
 * Implementacion generica de una cola dinamica (FIFO: First In, First Out) con referencias
 * al frente y al final.
 *
 * @param <T> Tipo de elementos en la cola.
 * @author melih
 */
public class ColaDinamica<T> {

    private NodoCola<T> frente;
    private NodoCola<T> fin;
    private int tamano;

    /**
     * Inicializa una cola dinamica vacia.
     */
    public ColaDinamica() {
        this.frente = null;
        this.fin = null;
        this.tamano = 0;
    }

    /**
     * Obtiene el nodo al frente de la cola.
     *
     * @return Nodo frente.
     */
    public NodoCola<T> getFrente() {
        return frente;
    }

    /**
     * Establece el nodo al frente de la cola.
     *
     * @param frente Nuevo nodo frente.
     */
    public void setFrente(NodoCola<T> frente) {
        this.frente = frente;
    }

    /**
     * Obtiene el nodo al final de la cola.
     *
     * @return Nodo final.
     */
    public NodoCola<T> getFin() {
        return fin;
    }

    /**
     * Establece el nodo al final de la cola.
     *
     * @param fin Nuevo nodo final.
     */
    public void setFin(NodoCola<T> fin) {
        this.fin = fin;
    }

    /**
     * Obtiene la cantidad de elementos en la cola.
     *
     * @return Numero de elementos.
     */
    public int getTamano() {
        return tamano;
    }

    /**
     * Establece la cantidad de elementos de la cola.
     *
     * @param tamano Nuevo tamano.
     */
    public void setTamano(int tamano) {
        this.tamano = tamano;
    }

    /**
     * Inserta un elemento al final de la cola.
     *
     * @param valor Elemento a encolar.
     */
    public void enqueue(T valor) {
        NodoCola<T> nuevo = new NodoCola<>(valor);
        if (isEmpty()) {
            frente = nuevo;          // primer elemento: es a la vez frente y final
        } else {
            fin.setSiguiente(nuevo); // se engancha despues del ultimo actual
        }
        fin = nuevo;
        tamano++;
    }

    /**
     * Extrae y devuelve el elemento al frente de la cola.
     *
     * @return Elemento extraido del frente.
     * @throws IllegalStateException Si la cola esta vacia.
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        T valor = frente.getDato();
        frente = frente.getSiguiente(); // el segundo elemento pasa a ser el nuevo frente
        if (frente == null) {
            fin = null;               // la cola quedo vacia: tambien se limpia el final
        }
        tamano--;
        return valor;
    }

    /**
     * Consulta el elemento al frente sin retirarlo.
     *
     * @return Elemento al frente.
     * @throws IllegalStateException Si la cola esta vacia.
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return frente.getDato();
    }

    /**
     * Indica si la cola no contiene elementos.
     *
     * @return {@code true} si esta vacia, {@code false} en caso contrario.
     */
    public boolean isEmpty() {
        return frente == null;
    }

    /**
     * Devuelve la cantidad de elementos almacenados en la cola.
     *
     * @return Tamano actual de la cola.
     */
    public int size() {
        return tamano;
    }
}