import java.util.Scanner;

public class readmeX_1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Scanner scNumeros = new Scanner(System.in);
        String titulo;
        int numeroEpisodios;
        int tiempoEpisodio;
        double tiempoTotal = 0;
        int tiempoHoras;
        double tiempoMinutos;
        System.out.println("¿como se llama la serie?");
        titulo = sc.nextLine();
        System.out.println("¿cuantos episodios quieres ver?");
        numeroEpisodios = scNumeros.nextInt();
        while (numeroEpisodios != 0) {
            System.out.println("¿cuanto tiempo dura este episodio en minutos?");
            tiempoEpisodio = scNumeros.nextInt();
            tiempoTotal = tiempoTotal + tiempoEpisodio;
            numeroEpisodios--;
        }
        tiempoHoras = (int) (tiempoTotal / 60);
        tiempoMinutos = tiempoTotal % 60;
        System.out.println(
                "has visto en total  " + tiempoHoras + " horas y " + tiempoMinutos + " minutos");
        if (tiempoTotal >= 180) {
            System.out.println("has organizado una maraton demasiado larga");
        }
        sc.close();
        scNumeros.close();
    }
}

/*
 * while
 * 
 * Una persona quiere ver una serie durante su tiempo libre.
 * 
 * El programa debe pedir el título de la serie y cuántos episodios quiere ver.
 * 
 * Por cada episodio, pedirá su duración en minutos y acumulará el tiempo total.
 * 
 * Al terminar, mostrará el tiempo total en minutos y horas.
 * 
 * Si supera los 180 minutos, avisará de que ha organizado una maratón demasiado
 * larga.
 */