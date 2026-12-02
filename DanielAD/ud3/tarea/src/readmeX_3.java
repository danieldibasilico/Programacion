import java.util.Scanner;

public class readmeX_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double tiempoCancion;
        String cancion;
        String respuesta = "s";
        double numeroCanciones = 0;
        double tiempoMedioCancion;

        while (respuesta.equals("s")) {
            System.out.println("introduce el nombre de la canion que quieres escuchar");
            cancion = sc.nextLine();
            System.out.println("¿quieres introducir otra cacion?  (s / n) ");
            respuesta = sc.nextLine();
            numeroCanciones++;
        }
        System.out.println("numero de canciones introducidas: " + numeroCanciones);
        System.out.println("¿quieres escuchar musica durante mas de una hora?");
        respuesta = sc.nextLine();
        System.out.println("¿cual es la media en minutos de cada cancion?");
        tiempoCancion = sc.nextDouble();
        tiempoMedioCancion = tiempoCancion * numeroCanciones;
        System.out.println("duracion aproximada de la lista: " + tiempoMedioCancion + " minutos");
        
        if (tiempoMedioCancion > 60) {
            System.out.println("la lista es larga");
        }
        System.out.println("la lista no es tan larga");
    }
}
/*
 * while
 * 
 * El usuario va introduciendo canciones que quiere escuchar.
 * 
 * Después de cada canción, el programa pregunta si quiere añadir otra,
 * respondiendo si o no.
 * 
 * Al terminar, mostrará el número de canciones introducidas y preguntará si la
 * persona quiere escuchar música durante más de una hora.
 * 
 * Para ello, el programa pedirá la duración media de cada canción y calculará
 * la duración aproximada de la lista.
 * 
 * Si la duración supera los 60 minutos, mostrará un mensaje indicando que la
 * lista es larga.
 */