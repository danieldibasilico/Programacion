package Clases;

import java.util.Arrays;

public class Informatica {
    private final int MAX = 15;
    private String nombre;
    private Ordenador[] ordenadores;
    private int contador = 0;

    public Informatica(String nombre) {
        this.nombre = nombre;
        this.ordenadores = new Ordenador[MAX];
    }

    public Informatica(String nombre, int numeroEquipos) {
        this.nombre = nombre;
        this.ordenadores = new Ordenador[numeroEquipos];
    }

    public Informatica(String nombre, Ordenador[] ordenadores) {
        this.nombre = nombre;
        this.ordenadores = new Ordenador[MAX];
    }

    @Override
    public String toString() {
        return "Informatica [nombre=" + nombre + ", ordenadores=" + Arrays.toString(ordenadores) + "]";
    }

    public boolean registrarOrdenador(int codigo, String marca, String modelo) {
        if (buscarEspacioLibre()) {
            if (ComprobarCodigoOrdenador(codigo)) {
                ordenadores[contador] = new Ordenador(codigo, marca, modelo);
                contador++;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
    

    public boolean buscarEspacioLibre() {
        for (int i = 0; i < ordenadores.length; i++) {
            if (ordenadores[i] == null) {
                return true;
            }
        }
        return false;

    }

    public boolean ComprobarCodigoOrdenador(int codigo) {
        for (int i = 0; i < ordenadores.length; i++) {
            if (ordenadores[i] == null) {
               }else{
                if (ordenadores[i].getCodigo() == codigo) {
                return false;
               }
            }
        }
        return true;
    }

}
