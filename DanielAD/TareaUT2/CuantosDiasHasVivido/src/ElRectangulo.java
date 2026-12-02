import java.util.Scanner;

public class ElRectangulo {
    public static void main(String[] args) {
     int base = 0;
     int altura = 0;
     int area;
     Scanner sc = new Scanner(System.in);

        System.out.println("Calcula el area y el perimetro de un triangulo");
        System.out.println("introduce la base");
        base = sc.nextInt();
        System.out.println("introduce la altura");
        altura = sc.nextInt();
        area = base*altura;
        int perimetro = 2*(base+altura);
        System.out.println("el area es de: " + area);
        System.out.println("el perimetro es de: " + perimetro);

    }
}
