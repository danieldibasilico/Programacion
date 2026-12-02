package objeto;

import java.time.LocalDate;

public class Tarea {
    private String nombre;
    private String descripcion;
    private LocalDate fechaVencimiento;
    private boolean completada = false;

    public Tarea(String nombre, String descripcion, LocalDate fechaVencimiento, boolean completada) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaVencimiento = fechaVencimiento;
    }

    public Tarea(String nombre, LocalDate fechaVencimiento) {
        this.nombre = nombre;
        this.fechaVencimiento = fechaVencimiento;
        this.descripcion = "";
    }

    public Tarea(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaVencimiento = fechaVencimiento.now();
    }

    public boolean completar() {
        if (completada) {
            return false;
        }
        this.completada = true;
        return true;
    }

    public boolean reabrir() {
        if (completada) {
            return true;
        }
        this.completada = false;
        return this.completada;
    }

    public void cambiarFechaVencimiento(LocalDate nuevaFecha) {
        this.fechaVencimiento = nuevaFecha;
    }

    public boolean estaVencida() {
        LocalDate fechaActual = LocalDate.now();
        if (fechaVencimiento.isBefore(fechaActual) && !completada) {
            return true;
        }
        return false;

    }

    public String mostrarInformacion(){
        return ("Nombre:" + nombre +" Descripcion:" + descripcion + " Fecha:"+fechaVencimiento + " Estado:"+completada);
    }
}
