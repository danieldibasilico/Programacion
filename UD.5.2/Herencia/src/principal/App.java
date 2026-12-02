package principal;

import java.time.LocalDate;

import objeto.Tarea;

public class App {
    public static void main(String[] args) throws Exception {



                Tarea[] tareas = new Tarea[20];

                tareas[0] = new Tarea("matematica","sumas",LocalDate.of(2026,3,10),true);

                System.out.println(tareas[0].mostrarInformacion());


    }
}
