import java.util.Scanner;

public class DeKilometrosAMillas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double kilometros; final double milla = 0.621371; double conversion;

        System.out.println("Indica la distancia en kilometros: ");
        kilometros = sc.nextDouble();
        conversion = kilometros*milla;
        System.out.println("Su distancia recorrida en kilometros es: " + kilometros + " kilometros " + " ,su distancia en millas es: " + conversion + " Milla");

    }
}