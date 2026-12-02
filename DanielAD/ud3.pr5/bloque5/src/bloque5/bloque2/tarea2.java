package bloque5.bloque2;

import java.util.Scanner;

public class tarea2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        System.out.println("Introduce un numero");
        numero = sc.nextInt();

        if(numero % 2 == 0){
            System.out.println("numero par");
        }else{
            System.out.println("numero impar");
        }
    }
}
/*Pide un número entero y muestra "Es par" o "Es impar". */