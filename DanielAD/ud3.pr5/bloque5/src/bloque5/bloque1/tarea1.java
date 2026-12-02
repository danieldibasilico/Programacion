package bloque5.bloque1;

import java.util.Scanner;

public class tarea1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String usuario;
        String contra;
        final String admin = "admin";
        final String password = "1234";

        System.out.println("ingresa usuario");
        usuario = sc.nextLine();
        if (usuario.equals(admin)) {
            System.out.println("usuario correcto");
            System.out.println("Ingrese contraseña");
            contra = sc.nextLine();
            if (contra.equals(password)) {
                System.out.println("Contraseña correcta");
                System.out.println("bienvenido");
            }
        } else
            System.out.println("usuario denegado");
    }
}
/*
 * Pide usuario y contraseña. El acceso es correcto únicamente si:
 * 
 * usuario = "admin"
 * 
 * contraseña = "1234"
 */
