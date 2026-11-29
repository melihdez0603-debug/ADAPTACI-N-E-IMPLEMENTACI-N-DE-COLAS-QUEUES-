package com.uthh.edd.unidad2.colas;

/**
 * Clase de prueba para comprobar el funcionamiento FIFO de {@link ColaDinamica}.
 *
 * @author melih
 */
public class PruebaCola {

    /**
     * Ejecuta las pruebas de encolado, consulta y desencolado.
     *
     * @param args Argumentos de linea de comandos.
     */
    public static void main(String[] args) {
        ColaDinamica<String> cola = new ColaDinamica<>();

        System.out.println("Cola vacia al inicio: " + cola.isEmpty());
        cola.enqueue("Primero");
        cola.enqueue("Segundo");
        cola.enqueue("Tercero");

        System.out.println("Tamano actual (size): " + cola.size());
        System.out.println("Elemento al frente (peek): " + cola.peek());

        while (!cola.isEmpty()) {
            System.out.println("Extraido con dequeue: " + cola.dequeue());
        }

        System.out.println("Cola vacia al final: " + cola.isEmpty());

        try {
            cola.dequeue();
        } catch (IllegalStateException ex) {
            System.out.println("Excepcion esperada: " + ex.getMessage());
        }
    }
}