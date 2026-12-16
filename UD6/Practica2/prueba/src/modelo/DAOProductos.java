package modelo;


import clases.Producto_practica2;

public class DAOProductos {

    private static Producto_practica2[] productos;
    private static final int MAX = 3;

    public static Producto_practica2[] devolverProductos() {

        if (productos == null) {
            // crear array
            int contador = 0;
            productos = new Producto_practica2[MAX];
            productos[contador] = new Producto_practica2(String.valueOf(contador++), "nombre" + contador, 15, 4);
            productos[contador] = new Producto_practica2(String.valueOf(contador++), "nombre" + contador, 16, 10);
            productos[contador] = new Producto_practica2(String.valueOf(contador++), "nombre" + contador, 17, 21);
        }

        return productos;

    }

}
