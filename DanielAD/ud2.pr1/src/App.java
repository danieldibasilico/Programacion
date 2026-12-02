import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Ingresa un número entero: ");
        Scanner scanner = new Scanner(System.in);
         final int numero = scanner.nextInt();
        //final numero += 3;
        System.out.println("El número ingresado es: " + numero);

    }
}
