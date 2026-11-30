
package colecciones;

import modelo.Alumno;

public class Colecciones {

    public static void main(String[] args) {

        Alumno[] grupo = new Alumno[2];

        grupo[0] = new Alumno("Leonardo");
        grupo[1] = new Alumno("Gabriela");

        for (int i = 0; i < grupo.length; i++) {
            System.out.println("Alumno " + (i + 1)
                    + " Nombre " + grupo[i].getNombre());
        }
    }
}
