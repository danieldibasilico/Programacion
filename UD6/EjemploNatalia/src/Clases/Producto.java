package Clases;


public class Producto {
    /*
     * Atributos:
     * 
     * codigoBarras: código de barras del producto (String).
     * nombre: nombre del producto.
     * marca: marca comercial.
     * cantidad: formato o cantidad del producto.
     * categoria: categoría a la que pertenece.
     * ingredientes: descripción de los ingredientes.
     * nutriscore: clasificación nutricional (A, B, C, D o E).
     */

    /* ejemplo DAO:new Producto("3017624010701","Crema de cacao",
    "Ferrero","400 g","Dulces","Azucar, aceite vegetal, cacao, avellanas","E"*/


    private String codigoBarras;
    private String nombre; 
    private String marca; 
    private String  cantidad; 
    private String categoria; 
    private String ingredientes;
    private String nutriscore;
    public Producto(String codigoBarras, String nombre, String marca, String cantidad, String categoria,
            String ingredientes, String nutriscore) {
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.marca = marca;
        this.cantidad = cantidad;
        this.categoria = categoria;
        this.ingredientes = ingredientes;
        this.nutriscore = nutriscore;
    }
    @Override
    public String toString() {
        return "Producto [codigoBarras=" + codigoBarras + ", nombre=" + nombre + ", marca=" + marca + ", cantidad="
                + cantidad + ", categoria=" + categoria + ", ingredientes=" + ingredientes + ", nutriscore="
                + nutriscore + "]";
    }
    public String getCodigoBarras() {
        return codigoBarras;
    }
  
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getCantidad() {
        return cantidad;
    }
    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public String getIngredientes() {
        return ingredientes;
    }
    public void setIngredientes(String ingredientes) {
        this.ingredientes = ingredientes;
    }
    public String getNutriscore() {
        return nutriscore;
    }
    public void setNutriscore(String nutriscore) {
        this.nutriscore = nutriscore;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((codigoBarras == null) ? 0 : codigoBarras.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Producto other = (Producto) obj;
        if (codigoBarras == null) {
            if (other.codigoBarras != null)
                return false;
        } else if (!codigoBarras.equals(other.codigoBarras))
            return false;
        return true;
    } 

    

  

    





}