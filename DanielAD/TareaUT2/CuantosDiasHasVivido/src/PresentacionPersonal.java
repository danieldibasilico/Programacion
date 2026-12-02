import java.util.Scanner;

public class PresentacionPersonal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad = 0; String nombre; String ciudad;
        
        System.out.println("Indica tu nombre: ");
        nombre = sc.nextLine();
        System.out.println("Indica tu edad: ");
        edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Indica tu ciudad: ");
        ciudad = sc.nextLine();
        System.out.println("Hola " + nombre + " tienes " + edad + " años y tu ciudad es: " + ciudad);
    }
}
