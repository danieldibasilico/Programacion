package modelo;


import clases.Producto;

public class DAOProductos {

    private static Producto[] productos;
    private static final int MAX = 3;

    public static Producto[] devolverProductos() {

        if (productos == null) {
            // crear array
            int contador = 0;
            productos = new Producto[MAX];
            productos[contador] = new Producto(String.valueOf(contador++), "nombre" + contador, 15, 4);
            productos[contador] = new Producto(String.valueOf(contador++), "nombre" + contador, 16, 10);
            productos[contador] = new Producto(String.valueOf(contador++), "nombre" + contador, 17, 21);
        }

        return productos;

    }

}
