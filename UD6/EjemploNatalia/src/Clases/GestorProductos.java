package Clases;


import java.util.ArrayList;

public class GestorProductos {

    private int numProductos; // número de productos almacenados actualmente

    private ArrayList<Producto> productos;

    public GestorProductos() {

        this.productos = new ArrayList<>();
        // esta variable no tiene mucho sentido, si usamos arrays dinámicos
        this.numProductos = productos.size();
    }

    /*
     * añadirá un producto al array si no existe otro con el mismo código de barras
     * y hay espacio disponible.
     * // como usamos arrays dinámicos, tendremos siempre espacio
     */
    public boolean altaProducto(Producto p) {
      
            productos.add(p);
           

        return true;

    }

    public boolean eliminarProducto(Producto p){
        return productos.remove(p);
    }

    // buscarProducto(String codigoBarras): buscará un producto por su código de
    // barras.

    public Producto buscarProducto(String codigoBarras) {
        for (Producto p : productos) {
            if (p.getCodigoBarras().equals(codigoBarras)) {
                // encontrado
                return p;
            }
        }
        return null;
    }

    // consultarTodos(): devolverá un array con todos los productos disponibles.
    public ArrayList<Producto> consultarTodos() {

        return productos;
    }

}