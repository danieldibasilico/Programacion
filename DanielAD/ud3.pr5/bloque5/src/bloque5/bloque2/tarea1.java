package bloque5.bloque2;

import java.util.Scanner;

public class tarea1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        numero = sc.nextInt();
        if (numero > 0 ) {
            System.out.println("es un numero positivo");
        } else{
            System.out.println("es numero negativo");
        }
        
    }
}
/*pide un numero y muestra si es positivo */