package clases;

public class Producto {

    private String codigoBarras;
    private String nombre;
    private String marca;
    private String cantidad;
    private String categoria;
    private String ingredientes;
    private String nutriScore;

    public Producto(String codigoBarras, String nombre, String marca, String cantidad, String categoria,
            String ingredientes, String nutriScore) {
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.marca = marca;
        this.cantidad = cantidad;
        this.categoria = categoria;
        this.ingredientes = ingredientes;
        this.nutriScore = nutriScore;
    }

    @Override
    public String toString() {
        return "Producto [codigoBarras=" + codigoBarras + ", nombre=" + nombre + ", marca=" + marca + ", cantidad="
                + cantidad + ", categoria=" + categoria + ", ingredientes=" + ingredientes + ", nutriScore="
                + nutriScore + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
                + super.toString() + "]";
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public String getNombre() {
        return nombre;
    }
}
