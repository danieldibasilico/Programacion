import java.util.Scanner;

public class UnaComidaEntreAmigos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa importe total de cuenta: ");
        double cuenta = sc.nextDouble();
        System.out.println("Ingresa numero de comensales: ");
        int comensales = sc.nextInt();
        System.out.println("El total a pagar por persona es: " + (cuenta/comensales));
    }
}
