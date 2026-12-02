import java.util.Scanner;

public class EsMayorDeEdad {
    public static void main(String[] args) {
        boolean esMayorDeEdad = true; int edad;
        Scanner sc = new Scanner(System.in);
        System.out.println("Indica tu edad en años");
        edad = sc.nextInt();
        esMayorDeEdad = (edad >= 18);
        System.out.println("¿eres mayor de edad? " + esMayorDeEdad);
    }
    
}
