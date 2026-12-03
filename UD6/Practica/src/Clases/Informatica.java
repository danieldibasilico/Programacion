package Clases;

import java.util.Arrays;

public class Informatica {
    private final int MAX = 15;
    private String nombre;
    private Ordenador[] ordenadores;

    public Informatica(String nombre) {
        this.nombre = nombre;
        this.ordenadores = new Ordenador[MAX];
    }

    public Informatica(String nombre, int numeroEquipos) {
        this.nombre = nombre;
        this.ordenadores = new Ordenador[numeroEquipos];
    }

    @Override
    public String toString() {
        return "Informatica [nombre=" + nombre + ", ordenadores=" + Arrays.toString(ordenadores) + "]";
    }

    public Ordenador[] getOrdenadores() {
        return ordenadores;
    }

    public void setOrdenadores(Ordenador[] ordenadores) {
        this.ordenadores = ordenadores;
    }

    

}
