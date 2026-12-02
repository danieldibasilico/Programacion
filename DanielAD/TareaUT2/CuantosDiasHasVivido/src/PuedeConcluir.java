import java.util.Scanner;

public class PuedeConcluir {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int edad = 0; boolean permisoDeConducir = true; boolean confirmacion = true;
    System.out.println("Indica tu edad: ");
    edad = sc.nextInt();
    System.out.println("Edad introducida: " + edad);
    System.out.println("escriba si tiene permiso de conducir true or false");
    permisoDeConducir = sc.nextBoolean();
    System.out.println("Buscando en la base de datos...");
    confirmacion = (edad >= 18 && permisoDeConducir == true);
    System.out.println("¿la persona es acta para conducir? " + confirmacion);
    }
}