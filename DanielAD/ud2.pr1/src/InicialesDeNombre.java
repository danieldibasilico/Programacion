import java.util.Scanner;

public class InicialesDeNombre {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        char letra1; char letra2;
        System.out.println("Introduce la primera inicial");
        letra1 = sc.nextLine().charAt(0);
        System.out.println("Introduce la segunda inicial");
        letra2 = sc.nextLine().charAt(0);   
        System.out.println("tu primera letra es: " + letra1);
        System.out.println("tu segunda letra es: " + letra2);
    }
}