package hashmappractica;

import java.util.HashMap;
import modelo.Estudiante;

public class HashMapPractica {

    public static void main(String[] args) {

        HashMap<String, Estudiante> estudiantes = new HashMap<>();

        Estudiante e1 = new Estudiante("Leonardo", 9.5);
        Estudiante e2 = new Estudiante("Gabriela", 9.8);
        Estudiante e3 = new Estudiante("Mauro", 9.2);
        Estudiante e4 = new Estudiante("Jorge", 9.0);

        estudiantes.put("E01", e1);
        estudiantes.put("E02", e2);
        estudiantes.put("E03", e3);
        estudiantes.put("E04", e4);

        // Imprimir todos los estudiantes
        System.out.println("LISTA DE ESTUDIANTES");

        for (Estudiante e : estudiantes.values()) {
            System.out.println(e.getNombre() + " - " + e.getNota());
        }

        // Consultar un estudiante mediante su clave
        System.out.println("\nESTUDIANTE CONSULTADO");

        Estudiante consulta = estudiantes.get("E03");

        System.out.println(consulta.getNombre() + " - " 
                + consulta.getNota());
    }
}