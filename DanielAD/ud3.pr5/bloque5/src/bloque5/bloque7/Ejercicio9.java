package bloque5.bloque7;

import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dia;
        System.out.println("dime un numero");
        dia = sc.nextInt();
        if (dia == 1) {
            System.out.println("es lunes");
        } else if (dia == 2) {
            System.out.println("es martes");
        } else if (dia == 3) {
            System.out.println("es miercoles");
        } else if (dia == 4) {
            System.out.println("es jueves");
        } else if (dia == 5) {
            System.out.println("es viernes");
        } else if (dia == 6) {
            System.out.println("es sabado");
        } else if (dia == 7) {
            System.out.println("es domingo");
        } else {
            System.out.println("El número no es un dia de la semana");
        }

        switch (dia) {
            case 1:
                System.out.println("es lunes");
                break;
            case 2:
                System.out.println("es martes");
                break;
            case 3:
                System.out.println("es miercoles");
                break;
            case 4:
                System.out.println("es jueves");
                break;
            case 5:
                System.out.println("es viernes");
                break;
            case 6:
                System.out.println("es sabado");
                break;
            case 7:
                System.out.println("es domingo");
                break;
            default:
                System.out.println("no es ningun dia de la semana");
                break;
        }
        sc.close();
    }
}
