package Principal;

import java.util.ArrayList;
import java.util.Scanner;

import Clases.GestorProductos;
import Clases.Producto;
import Clases.ProductoDAO;

public class App {

    private static GestorProductos gestor = new GestorProductos();
    private static ProductoDAO productoDAO = new ProductoDAO();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        //

        Scanner sc = new Scanner(System.in);
        String opcion;
        String codigo;

        do {

            System.out.println("Opción 1.Consultar un producto en el DAO");
            System.out.println("Opción 2. Mostrar todos los productos disponibles en el DAO");

            System.out.println("Opción 3. Dar de alta un producto en nuestra base de datos");
            System.out.println("Opción 4. Buscar un producto almacenado");

            System.out.println("Opción 5. Mostrar todos los productos almacenados");
            System.out.println("Opción 6. Modificar un producto");

            System.out.println("Opción 7. Eliminar un producto");

            System.out.println("\n Opción S. SALIR");

            opcion = sc.nextLine();
            switch (opcion) {
                case "1":
                    // Solicitar el código de barras del producto.
                    System.out.println("Introduce el código de barras");
                    // codigo = sc.nextLine();
                    // TODO - BORRAR ESTA LÍNEA QUE ES PARA PRUEBAS
                    codigo = "3017624010701";
                    Producto producto = productoDAO.consultarProducto(codigo);
                    if (producto != null) {
                        System.out.println(producto);
                    } else {
                        System.out.println("El producto " + codigo + " no se ha encontrado ");
                    }
                    break;
                case "2":
                    // Opción 2. Mostrar todos los productos disponibles en el DAO

                    Producto[] productos = productoDAO.consultarTodos();
                    for (Producto p : productos) {
                        System.out.println(p);
                    }

                    break;
                case "3":
                    if (altaProducto()) {
                        System.out.println("El producto se ha guardado correctamente");
                    } else {
                        System.out.println("EL producto NO se ha guardado");
                    }
                    ;
                    break;
                case "4":
                    // 4. Buscar un producto almacenado
                    codigo = "3017624010701";
                    producto = gestor.buscarProducto(codigo);
                    if (producto != null) {
                        System.out.println("PRODUCTO ENCONTRADO");
                        System.out.println(producto);
                    }
                    break;

                case "5":

                    // MOSTRAR TODOS LOS PRODUCTOS ALMACENADOS

                    mostrarTodosProductos();

                    break;
                case "6":
                    // MODIFICAR UN PRODUCTO
                     codigo = "3017624010701";
                     modifiarProducto(codigo); 
                     

                case "7":
                    // eliminar un producto
                    // PRUEBA
                    // PEDIR DATOS AL USUARIO DEL CÓDIGO DE BARRAS
                    codigo = "3017624010701";
                    eliminarProducto(codigo);
                    break;

                case "S":
                    System.out.println("FIN");
                    break;

                case "s":
                    System.out.println("FIN");
                    break;

                default:
                    System.out.println("OPCIÓN NO VÁLIDA");
            }

        } while (!opcion.equals("S"));

    }

    /*
     * Solicitar el código de barras del producto.
     * Comprobar si ya está almacenado en nuestro gestor.
     * Si ya existe, mostrar un mensaje indicando que no se puede registrar de
     * nuevo.
     * Si no existe, consultar el producto en ProductoDAO.
     * Si el producto existe en el DAO, añadirlo a nuestro GestorProductos.
     * Si no existe en el DAO, informar al usuario.
     */

    public static boolean altaProducto() {

        // PEDIR EL CÓDIGO DE BARRAS
        // * Comprobar si ya está almacenado en nuestro gestor.

        // TOdo - PEDIR DATOS Y SUSTITUIR PRUEBA

        Producto p = productoDAO.consultarProducto("3017624010701");

        if (gestor.buscarProducto(p.getCodigoBarras()) != null) {
            // el producto ya existe, no se da de alta
            return false;
        }
        if (!gestor.altaProducto(p)) {

            // consultar el producto en el DAO
            Producto producto = productoDAO.consultarProducto(p.getCodigoBarras());
            if (producto != null) {
                // dar de alta

                return gestor.altaProducto(producto);
            }

        } else {
            return true;
        }
        return true;

    }

    /*
     * Solicitar el código de barras.
     * Buscar el producto en nuestro gestor.
     * Si existe, eliminarlo del array y actualizar el número de productos
     * almacenados.
     */

    public static boolean eliminarProducto(String codigoBarras) {
        Producto p = gestor.buscarProducto(codigoBarras);

        return gestor.eliminarProducto(p);

    }

    /**
     * 
     * 
     * Solicitar el código de barras del producto.
     * Buscarlo en nuestro gestor.
     * Si existe, permitir modificar sus datos (nombre, marca, cantidad, categoría o
     * ingredientes).
     * El código de barras no podrá modificarse.
     * 
     * @param codigo
     * @return
     */
    public static boolean modifiarProducto(String codigo) {
        Producto producto = gestor.buscarProducto(codigo);
        if (producto != null) {
            System.out.println("Selecciona los datos que quieres modificar");

            System.out.println("1.nombre");
            System.out.println("2. marca");
            System.out.println("3.candidad");
            System.out.println("4. categoría");
            System.out.println("5.ingredientes");
            System.out.println("Cualquier otra tecla  = CANCELAR");
            String opcion = sc.nextLine();
            switch (opcion) {
                case "1":
                    System.out.println("Introduce el nombre");
                    producto.setNombre(sc.nextLine());
                    break;
                case "2":
                    System.out.println("Introduce la marca");
                    producto.setMarca(sc.nextLine());
                    break;
                case "3":
                    System.out.println("Introduce la candidad");
                    producto.setCantidad(sc.nextLine());
                    break;
                case "4":
                    System.out.println("Introduce la categoría");
                    producto.setCategoria(sc.nextLine());
                    break;
                case "5":
                    System.out.println("Introduce los ingredientes");
                    producto.setIngredientes(sc.nextLine());
                    break;
                default:
                    System.out.println("OPERACIÓN CANCELADA");
                    return false;

            }

        }
        return true;

    }

    public static void mostrarTodosProductos() {

        ArrayList<Producto> productos = gestor.consultarTodos();

        for (Producto p : productos) {
            System.out.println(p);
        }

    }

}