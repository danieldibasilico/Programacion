import java.util.Scanner;

public class tarea2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String respuesta = "";
        int personasEncuestadas = 0;
        int personasLeidoObra = 0;
        double porcentaje = 0;
        do {
            System.out.println("has leido alguna obra de cervantes? (s/n)");
            respuesta = sc.nextLine();

            if (respuesta.equals("s")) {
                personasEncuestadas++;
                personasLeidoObra++;
                System.out.println("¿has leido alguna obra de cervantes? (s/n): " + respuesta);
            } else if (respuesta.equals("n")) {
                personasEncuestadas++;
                System.out.println("¿has leido alguna obra de cervantes? (s/n): " + respuesta);
            }

        } while (respuesta.equals("s") || respuesta.equals("n"));

        porcentaje = ((double)personasLeidoObra * 100) / personasEncuestadas;
        System.out.println("se ha encuestado a :" + personasEncuestadas + " personas");
        System.out.println("de los encuestados han leido una obra: " + personasLeidoObra + " personas");
        System.out.println("porcentaje de personas que han leido la obra: " + porcentaje + "%");
        sc.close();
    }
}
/*
 * En una actividad de la Semana Cervantina se pregunta a los asistentes si han
 * leído alguna obra de Cervantes.
 * 
 * El programa debe preguntar:
 * 
 * ¿Has leído alguna obra de Cervantes? (s/n):
 * 
 * Mientras el usuario responda s o n, seguirá preguntando.
 * 
 * Al introducir cualquier otra letra, finalizará el programa.
 * 
 * Al terminar deberá mostrar:
 * 
 * Número de personas encuestadas.
 * 
 * Número de personas que han leído alguna obra.
 * 
 * Porcentaje de personas que han respondido que sí.
 * 
 * Ejemplo:
 * 
 * ¿Has leído alguna obra de Cervantes? (s/n): s
 * ¿Has leído alguna obra de Cervantes? (s/n): n
 * ¿Has leído alguna obra de Cervantes? (s/n): s
 * ¿Has leído alguna obra de Cervantes? (s/n): n
 * ¿Has leído alguna obra de Cervantes? (s/n): x
 * 
 * Personas encuestadas: 4
 * Han leído alguna obra: 2
 * Porcentaje: 50.0 %
 * 
 */