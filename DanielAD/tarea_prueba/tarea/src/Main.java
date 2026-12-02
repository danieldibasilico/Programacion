import java.util.Scanner;

public class Main extends Libros{
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        int seleccion = 0;
        String eleccion1 = "1- agregar libro";
        String eleccion2 = "2- prestar un libro";
        String eleccion3 = "3- devolver libro";
        String eleccion4 = "4- listado actual de libros";

        System.out.println("Bienvenido");
        System.out.println("Seleccione:");
        System.out.println(eleccion1);
        System.out.println(eleccion2);
        System.out.println(eleccion3);
        System.out.println(eleccion4);

        seleccion = scanner.nextInt();
        
        System.out.println("has seleccionado la opcion" + seleccion);

    }
}