package clases;

public class ProductosDAO {

    private Producto[] productos;

    public ProductosDAO(Producto[] productos) {
        this.productos = productos;
    }

    public Producto consultarProducto(String codigoBarras) {
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                if (productos[i].getCodigoBarras() == codigoBarras) {
                    return productos[i];
                }
            }
        }
        return null;
    }

    public Producto[] consultarTodos() {
        return productos;
    }

    public Producto consultarPorNombre(String nombre) {
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                if (productos[i].getNombre() == nombre) {
                    return productos[i];
                }
            }
        }
        return null;
    }

}
