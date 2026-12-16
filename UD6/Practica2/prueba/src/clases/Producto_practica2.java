package clases;

public class Producto_practica2 {
    private String codigo;
    private String nombre;
    private double precio;
    private int tipoIva;

    public Producto_practica2(String codigo, String nombre, double precio, int iva) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.tipoIva = iva;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getIva() {
        return tipoIva;
    }

    public double calcularIva(){
        double totalIva;
        totalIva = precio * tipoIva/100;
        return totalIva;
    }
    public double calcularPrecioConIva(){
        double precio;
        precio = this.precio * calcularIva();
        return precio;
    }

    @Override
    public String toString() {
        return "Producto [codigo=" + codigo + ", nombre=" + nombre + ", precio=" + precio + ", iva=" + tipoIva + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((codigo == null) ? 0 : codigo.hashCode());
        result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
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
        Producto_practica2 other = (Producto_practica2) obj;
        if (codigo == null) {
            if (other.codigo != null)
                return false;
        } else if (!codigo.equals(other.codigo))
            return false;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        return true;
    }


}
