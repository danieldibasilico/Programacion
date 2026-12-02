import java.util.Scanner;

public class SonIguales {
    public static void main(String[] args) {
        int numero1; int numero2; boolean comparacion = true;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introduce el numero 1: ");
        numero1 = sc.nextInt();
        System.out.println("Introduce el numero 2: ");
        numero2 = sc.nextInt();
        comparacion = (numero1 == numero2);
        System.out.println("¿Son los mismos numeros? " + comparacion);
    }
}