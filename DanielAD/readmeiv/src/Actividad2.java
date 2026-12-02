import java.util.Scanner;

public class Actividad2 {
    public static void main(String[] args) throws Exception {
        // variables
        Scanner sc = new Scanner(System.in);
        String titulo;
        int ayoDeEstreno;
        int duracionMinutos;
        int puntuacionObtenida;
        int numeroDeEspectadores;
        int duracionHoras;
        int ayoDePelicula;
        int duracionMinutos2;
        boolean disponible;
        boolean laPeliculaEsLarga;
        boolean peliculaPopularYDisponible;
        boolean popular;
        final int minutos = 60;
        final int ayoActual = 2026;

        // peticion de datos
        System.out.println("Inserte titulo de la pelicula");
        titulo = sc.nextLine();
        System.out.println("Introduce el año de estreno");
        ayoDeEstreno = Integer.parseInt(sc.nextLine());
        System.out.println("Introduce el la duracion en minutos");
        duracionMinutos = Integer.parseInt(sc.nextLine());
        System.out.println("Introduce la puntuacion obtenida");
        puntuacionObtenida = Integer.parseInt(sc.nextLine());
        System.out.println("Introduce el numero de espectadores");
        numeroDeEspectadores = Integer.parseInt(sc.nextLine());
        System.out.println("Se encuentra disponible? (true or false)");
        disponible = sc.nextBoolean();

        duracionHoras = duracionMinutos / minutos;
        duracionMinutos2 = duracionMinutos % minutos;
        ayoDePelicula = ayoActual - ayoDeEstreno;
        laPeliculaEsLarga = duracionMinutos >= 120;
        popular = numeroDeEspectadores >= 1000000;
        peliculaPopularYDisponible = disponible && popular;

        System.out.println("La pelicula tiene por nombre: " + titulo);
        System.out.println("La pelicula tiene: " + ayoDePelicula + " años de antiguedad");
        System.out.println("la pelicula tiene una duracion de " + duracionHoras + " horas y " + duracionHoras + "minutos") ;
        System.out.println("¿es una pelicula larga?" + laPeliculaEsLarga );
        System.out.println("Tiene una puntuacion de:" + puntuacionObtenida + " puntos");
        System.out.println("la pelicula es popular y se encuentra disponible? " + peliculaPopularYDisponible);


    }
}

/*
 * Análisis de una película
 * 
 * Una plataforma de streaming quiere almacenar algunos datos básicos sobre una
 * película.
 * 
 * Solicita al usuario, usando solamente la entrada de cadenas de caracteres
 * (nextLine())
 * 
 * Título. Año de estreno. Duración en minutos. Puntuación obtenida por la
 * película, entre 0 y 10.
 * Número de espectadores.Si la película está disponible actualmente
 * (true/false).
 * 
 * El programa deberá calcular:
 * 
 * La duración expresada en horas y minutos. La edad de la película tomando como
 * referencia el año actual.
 * La puntuación expresada también sobre 100. Si la película puede considerarse
 * larga, cuando su duración sea superior a
 * 120 minutos. Si puede considerarse una película popular, cuando haya sido
 * vista por más de 1.000.000 de personas.
 * Si está disponible y además es popular.
 * 
 * Todas estas condiciones deberán almacenarse en variables boolean.
 * 
 * Importante: no se debe utilizar todavía ninguna estructura condicional.
 * El programa simplemente calculará y mostrará los resultados.
 */