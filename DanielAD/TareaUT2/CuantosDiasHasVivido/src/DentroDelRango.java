import java.util.Scanner;

public class DentroDelRango {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad = 0; boolean rangoEdad = true;
        System.out.println("agrega una edad para verificar si esta entre 18 y 35");
        edad = sc.nextInt();
        rangoEdad = (edad <=35 && edad >= 18);
        System.out.println("¿se encuentra dentro de la edad? " + rangoEdad);
    }
}
