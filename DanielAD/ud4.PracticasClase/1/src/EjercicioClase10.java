import java.util.Scanner;

public class EjercicioClase10 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        String [] notasAlumno = {"aprobado","suspenso","aprobado","aprobado"};
        String[] evaluaciones ={"primero","segundo","ordinaria","extraordinaria"};


    }

    public static int[] modificarNotas(){
        boolean opcion = false;
do{
    try{
  System.out.println("introduce la evaluacion que quieres cambiar: (primera = 1 ,segunda = 2 ,ordinaria = 3 ,extraordinaria = 4");
  int materia = sc.nextInt();
    if (materia > 0) {
         opcion = true;
    }
    }catch (Exception e) {
        System.out.println("no es un caracter valido");
    }
}while(opcion);

     
        return null;
        
    }


}
/*Ejercicio 3
 * Crea una función que permite modificar las notas de un alumno que se reciben
 * en el siguiente formato {"aprobado","aprobado", "aprobado","aprobado"), que
 * corresponden a las evaluaciones {primera, segunda, ordinaria,
 * extraordinaria}. El orden de las evaluaciones podría cambiar, por ejemplo {
 * "extraordinaria","ordinaria","primera","segunda"} 
 * la función pide al usuario que introduzca la evaluación que quiere cambiar, 1
 * = primera 2 = segunda 3 = ordinaria 4 = extraordinaria si no se introduce una
 * opción válida, se seguirá pidiendo
 * después le pedirá la nota (numérica) de la evaluación, y con esa nota
 * numérica la traducirá a
 * "suspenso" <5 "aprobado" >=5
 * En el programa principal, haremos la prueba con las notas { "aprobado",
 * "suspenso", "aprobado",null} invocando la función cambiarNotas, y después
 * mostraremos las notas modificadas.*/