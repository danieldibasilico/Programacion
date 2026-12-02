import java.util.Scanner;

public class readmeX_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner scNumeros = new Scanner(System.in);
        final double presupuesto = 80;
        String nombreActividad;
        double costeActividad;
        double gastoTotal = 0;
        int actividadesCostotas = 0;
        int nActividades = 0;
        System.out.println("¿cuantas actividades vas a realizar?");
        nActividades = scNumeros.nextInt();

        for (int i = 0; i < nActividades; nActividades--) {
            System.out.println("nombre de la actividad");
            nombreActividad = sc.nextLine();
            System.out.println("¿coste de la actividad?");
            costeActividad = scNumeros.nextDouble();
            gastoTotal = costeActividad + gastoTotal;
            if (costeActividad >= 20) {
                actividadesCostotas++;
            }

        }

    }
}
/*
 * for
 * 
 * Una persona dispone de 80 € para sus actividades de ocio durante el fin de
 * semana.
 * 
 * El programa preguntará cuántas actividades va a realizar. Para cada una,
 * solicitará el nombre de la actividad y su coste.
 * 
 * Debe calcular el gasto total, contar cuántas actividades cuestan más de 20 €
 * y comprobar si se ha superado el presupuesto.
 * 
 * Al finalizar, mostrará el dinero restante o cuánto se ha excedido.
 */