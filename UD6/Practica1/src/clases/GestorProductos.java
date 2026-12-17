package clases;

import java.util.Arrays;

public class GestorProductos {

    private Producto[] productos = new Producto[50];
    private int numProductos = 0;

    public boolean altaProducto(String codigodeBarras, String nombre, String marca,
            String cantidad, String categoria, String ingredientes, String nutriScore) {
        for (int i = 0; i < this.productos.length; i++) {
            if (this.productos[i] == null) {
                this.productos[numProductos] = new Producto(codigodeBarras, nombre, marca, cantidad, categoria,
                        ingredientes, nutriScore);
                numProductos++;
                return true;

            }
        }

        return false;

    }

    public Producto consultarProducto(String codigoBarras) {
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                if (productos[i].getCodigoBarras().equalsIgnoreCase(codigoBarras)) {
                    return productos[i];
                }
            }
        }
        return null;
    }

    public Producto[] consultarTodos() {
        return productos;
    }

    public int consultarNumeroProducto(String codigoBarras) {
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null) {
                if (productos[i].getCodigoBarras().equalsIgnoreCase(codigoBarras)) {
                    return i;
                }
            }
        }
        return 51;
    }

    public Producto modificarProducto(String codigoBarra, String opcionModificar, String modificador) {
        int id = consultarNumeroProducto(codigoBarra);
        switch (opcionModificar) {
            case "1":// nombre
                productos[id].setNombre(modificador);
                break;
            case "2":// marca
                productos[id].setMarca(modificador);
                break;
            case "3":// cantidad
                productos[id].setCantidad(modificador);
                break;
            case "4":// categoria
                productos[id].setCategoria(modificador);
                break;
            case "5":// ingrediente
                productos[id].setIngredientes(modificador);
                break;
            case "6":// nutriscore
                productos[id].setNutriScore(modificador);
                break;

            default:
                System.out.println("opcion no disponible");
                break;
        }

        return null;

    }

    public boolean borrarProducto(String codigoBarra) {

        int id = consultarNumeroProducto(codigoBarra);
        productos[id].setCodigoBarras(null);
        productos[id].setNombre(null);
        productos[id].setMarca(null);
        productos[id].setCantidad(null);
        productos[id].setCategoria(null);
        productos[id].setIngredientes(null);
        productos[id].setNutriScore(null);
        return false;

    }

    public int contarProductos() {
        return numProductos;
    }

    @Override
    public String toString() {
        return "roductos=" + Arrays.toString(productos);
    }

}
