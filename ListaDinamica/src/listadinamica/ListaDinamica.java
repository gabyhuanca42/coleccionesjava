
package listadinamica;

import java.util.ArrayList;
import modelo.Producto;

public class ListaDinamica {

    public static void main(String[] args) {

        ArrayList<Producto> productos = new ArrayList<>();

        Producto p1 = new Producto(1, "Leche", 1);
        Producto p2 = new Producto(2, "Harina", 0.60);
        Producto p3 = new Producto(3, "Huevos", 0.20);

        // Añadir a la lista
        productos.add(p1);
        productos.add(p2);
        productos.add(p3);

        System.out.println("LISTA DE PRODUCTOS");

        int i = 1;

        for (Producto p : productos) {
            System.out.println("Producto " + i);
            System.out.println(p.getCodigo());
            System.out.println(p.getNombre());
            System.out.println(p.getPrecio());
            i++;
        }

        // Buscar un producto por su posicion
        System.out.println("\nPRODUCTO CONSULTADO");

        Producto p = productos.get(0);

        System.out.println(p.getCodigo());
        System.out.println(p.getNombre());
        System.out.println(p.getPrecio());

        // Eliminar un producto
        productos.remove(1);

        System.out.println("\nLISTA DESPUES DE ELIMINAR");

        i = 1;

        for (Producto pd : productos) {
            System.out.println("Producto " + i);
            System.out.println(pd.getCodigo());
            System.out.println(pd.getNombre());
            System.out.println(pd.getPrecio());
            i++;
        }
    }
}
