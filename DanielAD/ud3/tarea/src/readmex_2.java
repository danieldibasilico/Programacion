import java.util.Scanner;

public class readmex_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner scNumeros = new Scanner(System.in);
        int numeroPartidas;
        String nombreJuego;
        int puntaje = 0;
        int puntajeTotal = 0;
        int partidasTotales;
        System.out.println("¿cuantas partidas vas a jugar?");
        numeroPartidas = scNumeros.nextInt();
        partidasTotales = numeroPartidas;
        for (int i = 0; numeroPartidas != i; numeroPartidas--) {
            System.out.println("nombre del juego: ");
            nombreJuego = sc.nextLine();
            System.out.println("puntos obtenidos: ");
            puntaje = scNumeros.nextInt();
            puntajeTotal = puntajeTotal + puntaje;
            System.out.println("nombre del juego: " + nombreJuego + " puntos obtenidos: " + puntaje);
        }

        if (puntajeTotal >= 100) {
            System.out.println("tu nivel es oro con: " + puntajeTotal+ " puntos");
        } else if (puntajeTotal <= 50) {
            System.out.println("tu nivel es plata: " + puntajeTotal+ " puntos");
        } else {
            System.out.println("tu nivel es bronce: " + puntajeTotal+ " puntos");
        }
        if (partidasTotales >= 5) {
            System.out.println("deberias descansar");
        }
        sc.close();
        scNumeros.close();
    }
}
/*
 * for
 * 
 * El usuario indica cuántas partidas va a jugar.
 * 
 * En cada partida introduce el nombre del juego y los puntos obtenidos.
 * 
 * El programa debe contar cuántas partidas ha ganado (más de 100 puntos),
 * cuántas ha perdido (menos de 50) y cuántas han quedado en un resultado
 * intermedio.
 * 
 * Al final, mostrará las estadísticas y recomendará descansar si ha jugado más
 * de cinco partidas.
 */