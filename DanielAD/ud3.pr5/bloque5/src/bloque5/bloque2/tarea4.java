package bloque5.bloque2;

import java.util.Scanner;

public class tarea4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroUNo;
        int numeroDos;
        System.out.println("Introduce 2 numeros para saber cual está mas cerca del cero");
        System.out.println("introduce numero 1");
        numeroUNo = sc.nextInt();
        System.out.println("introduce numero 2");
        numeroDos = sc.nextInt();

        int dist1 = Math.abs(numeroUNo);
        int dist2 = Math.abs(numeroDos);

        if(dist1 < dist2){
                System.out.println(dist1  + " esta mas cerca del 0");
        }else if(dist2 < dist1){
            System.out.println(dist2 + " es mas cercano a 0");
        }else{
            System.out.println("los 2 numeros estan cerca del cero");
        }
        
    }
}
/*Pide dos números y muestra cuál está más cerca de cero. */