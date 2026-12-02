import java.util.Scanner;

public class ComprobarUnaNota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int notaAlumno = 0; boolean comprobacion = true; boolean validacion = true;

        System.out.println("Introduce tu nota");
        notaAlumno = sc.nextInt();
        comprobacion = notaAlumno >= 5;
        validacion = notaAlumno >= 0 &&  notaAlumno <=10;
        System.out.println("¿ha aprobado? " + comprobacion + " ¿la nota es valida? " + validacion);
    }
}
