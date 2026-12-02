import java.util.Scanner;

public class EjercicioClase4 {
    public static void main(String[] args) {
        /*
         * Requisitos
         * Escribe una función obtenerExtension(String nombreArchivo) que devuelva la
         * extensión de un archivo, sin incluir el punto.
         * Condiciones:
         * Si el nombre contiene un punto, devolverá la cadena que aparece después del
         * último punto.
         * Si no contiene ningún punto, devolverá "sin extensión".
         * Si el nombre termina en un punto, devolverá "sin extensión".
         * Ejemplos
         * Nombre del archivo Resultado
         * foto.png png
         * documento.pdf pdf
         * archivo.tar.gz gz
         * README sin extensión
         * archivo. sin extensión
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("escribe el archivo");
        String nombreArchivo = sc.nextLine();
        String nomreObtenido = obtenerExtension(nombreArchivo);
        System.out.println(nomreObtenido);
        sc.close();

    }

    public static String obtenerExtension(String nombreArchivo) {
        if (nombreArchivo.endsWith(".")) {
            return "Sin extension";
        } else if (nombreArchivo.contains(".")) {
            int posicion = nombreArchivo.lastIndexOf("."); //guardo la posicion donde se encuentra el ultimo caracter en este caso de un punto "."
            return nombreArchivo.substring(posicion + 1); //escribo lo que este en el String desde ese punto ultimo en posicion +1 hasta el final
        } else {
            return "Sin extension";
        }
    }
}
