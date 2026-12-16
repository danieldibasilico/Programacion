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

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setIngredientes(String ingredientes) {
        this.ingredientes = ingredientes;
    }

    public void setNutriScore(String nutriScore) {
        this.nutriScore = nutriScore;
    }

    
}
