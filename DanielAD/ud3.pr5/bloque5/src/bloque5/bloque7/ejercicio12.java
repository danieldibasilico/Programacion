package bloque5.bloque7;

import java.util.Scanner;

public class ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe 5 numeros");
        int a;
        int b;
        int c;
        int d;
        int e;
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();
        e = sc.nextInt();

        if (a > b && a > c && a > d && a > e) {
            System.out.println("este es el numero mayor " + a);
        } else if (b > a && b > c && b > d && b > e) {
            System.out.println("este es el numero mayor " + b);
        } else if (c > a && c > b && c > d && c > e) {
            System.out.println("este es el numero mayor " + c);
        } else if (d > a && d > b && d > c && b > e) {
            System.out.println("este es el numero mayor " + d);
        } else if (e > a && e > b && e > c && e > d) {
            System.out.println("este es el numero mayor " + e);
        }
        sc.close();
    }
}
