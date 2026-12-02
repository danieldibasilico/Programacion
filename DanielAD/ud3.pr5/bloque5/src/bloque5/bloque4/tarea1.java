package bloque5.bloque4;

import java.util.Scanner;

public class tarea1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota;
        nota = sc.nextInt();
        if(nota >= 5 && nota < 7){
            System.out.println("has aprobado");
        }
        if (nota >= 7 && nota < 9) {
            System.out.println("has sacado un notable");
        }
        if (nota >= 9) {
            System.out.println("has sacado un sobresaliente");
        }

    }
}

/*Pide una nota y muestra:

"Aprobado" si ≥ 5

"Notable" si ≥ 7

"Sobresaliente" si ≥ 9

Ojo: aquí el alumno tendrá que pensar si los if deben ser independientes o no. */