package clases;

public class GestorProductos {

    private Producto[] productos;
    private int numProductos = 0;

    public boolean altaProducto(String codigodeBarras, String nombre, String marca,
            String cantidad, String categoria, String ingredientes, String nutriScore) {
        for (int i = 0; i < this.productos.length; i++) {
            if (this.productos[i] == null) {
                this.productos[numProductos] = new Producto(codigodeBarras, nombre, marca, cantidad, categoria, ingredientes,nutriScore);
                numProductos++;
                return true;

            }
        }

        return false;

    }

}
