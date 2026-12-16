package clases;

public class LineaPedido {

    private Producto_practica2 producto;
    private int cantidad;

    public LineaPedido(Producto_practica2 producto, int cantiad) {
        this.producto = producto;
        this.cantidad = cantiad;
    }

    public Producto_practica2 getProducto() {
        return producto;
    }

    public int getCantiad() {
        return cantidad;
    }

    @Override
    public String toString() {
        return "LineaPedido [producto=" + producto + ", cantiad=" + cantidad + "]";
    }

    public double tipoIva() {
        return producto.getIva() * cantidad;
    }

    public double calcularSubtotal() {

        return producto.getPrecio() * cantidad;

    }

    public double calcularIVA() {
        return producto.calcularIva() * cantidad;

    }

    public double calcularTotal() {
        return producto.calcularPrecioConIva() * cantidad;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        LineaPedido other = (LineaPedido) obj;
        if (producto == null) {
            if (other.producto != null)
                return false;
        } else if (!producto.equals(other.producto))
            return false;
        if (cantidad != other.cantidad)
            return false;
        return true;
    }

    public boolean tieneProducto (String codigo){
        return producto.getCodigo().equals(codigo);
    }

    public void incrementarCantidad(int cantidad){
        this.cantidad += cantidad;
    }
    
}
