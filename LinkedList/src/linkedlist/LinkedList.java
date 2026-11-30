
package linkedlist;

import modelo.Turno;

public class LinkedList {

    public static void main(String[] args) {

        java.util.LinkedList<Turno> fila =
                new java.util.LinkedList<>();

        Turno t1 = new Turno(1, "Leonardo");
        Turno t2 = new Turno(2, "Gabriela");

        fila.addLast(t1);
        fila.addLast(t2);

        System.out.println("Turnos: " + fila);

        // Agregar a Mauro al inicio
        Turno t3 = new Turno(3, "Mauro");
        fila.addFirst(t3);

        System.out.println("Agregar al inicio: " + fila);

        // Agregar a Jorge al final
        Turno t4 = new Turno(4, "Jorge");
        fila.addLast(t4);

        System.out.println("Agregar al final: " + fila);

        // Eliminar el turno del inicio
        System.out.println("Eliminado del inicio: " 
                + fila.removeFirst());

        System.out.println("Turnos restantes: " + fila);

        // Eliminar el turno del final
        System.out.println("Eliminado del final: " 
                + fila.removeLast());

        System.out.println("Turnos finales: " + fila);
    }
}
