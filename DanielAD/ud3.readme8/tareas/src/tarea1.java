import java.util.Scanner;

public class tarea1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int numeroVisitantes = 0;
        int totalvisitante = 0;
        int totalgrupos = 0;
        try {
            do {
                System.out.println("¿cuantos visitantes han entrado?");
                numeroVisitantes = sc.nextInt();

                if (numeroVisitantes > 0) {

                    totalvisitante = numeroVisitantes + totalvisitante;
                    totalgrupos++;
                    System.out.println(
                            "El grupo numero: " + totalgrupos + " ha tenido: " + numeroVisitantes + " visitantes");
                }
            } while (numeroVisitantes != 0);
            // mientras que numVisitantes sea distinto de cero, continua, o vuelve

            System.out.println("programa terminado...");
            System.out.println("enviando resultados del dia");
            System.out.println("numero de visitantes total: " + totalvisitante);
            System.out.println("numero total de grupos: " + totalgrupos);
        } catch (Exception e) {
            System.out.println("ha ocurrido un error");

        }
        sc.close();
    }
}
/*
 * Durante la Semana Cervantina se quiere registrar el número de visitantes que
 * acceden a una actividad.
 * 
 * El programa debe pedir el número de visitantes que van entrando, uno a uno.
 * 
 * Mientras el número introducido sea mayor que 0, continuará pidiendo
 * visitantes. Cuando se introduzca 0, terminará el registro. Al finalizar, debe
 * mostrar: El número total de visitantes. El número de grupos registrados.
 * 
 * Ejemplo:
 * 
 * Visitantes del grupo: 25
 * Visitantes del grupo: 18
 * Visitantes del grupo: 32
 * Visitantes del grupo: 12
 * Visitantes del grupo: 0
 * 
 * Total de visitantes: 87
 * Número de grupos: 4
 * 
 */
