package principal;

import java.util.Scanner;

import clases.GestorProductos;
import clases.Producto;
import clases.ProductosDAO;

public class App {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        ProductosDAO productos = new ProductosDAO();
        GestorProductos gestorProductos = new GestorProductos();
        String opcion = "";

        do {
            System.out.println("===========Gestion de productos===========");
            System.out.println("1. Consultar un producto en el DAO");
            System.out.println("2. Mostrar todos los productos disponibles en el DAO");
            System.out.println("3. Dar de alta un producto en nuestra base de datos");
            System.out.println("4. Buscar un producto almacenado");
            System.out.println("5. Mostrar todos los productos almacenados");
            System.out.println("6. Modificar un producto");
            System.out.println("7. Eliminar un producto");
            System.out.println("8. Mostrar número de productos almacenados");
            System.out.println("0. Salir");
            opcion = (sc.nextLine());

            switch (opcion) {
                case "1":
                    Producto encontrado;
                    System.out.println("Codigo de barras del producto a consultar");
                    String codigoBarra = sc.nextLine();
                    if ((encontrado = productos.consultarProducto(codigoBarra)) != null) {
                        System.out.println("PRODUCTO ENCONTRADO ");
                        System.out.println(encontrado.toString());
                    } else {
                        System.out.println("No se ha encontrado el producto");
                    }

                    break;
                case "2":
                    Producto[] muestra = productos.consultarTodos();
                    for (int i = 0; i < muestra.length; i++) {
                        System.out.println(muestra[i].toString());
                    }

                    break;
                case "3":
                        System.out.println("Dime el codigo de barra del producto a dar de alta");
                        codigoBarra = sc.nextLine();
                        System.out.println("Dime el nombre del producto a dar de alta");
                        String nombre = sc.nextLine();
                        System.out.println("Dime la marca del producto a dar de alta");
                        String marca = sc.nextLine();
                        System.out.println("Dime la cantidad del producto a dar de alta");
                        String cantidad = sc.nextLine();
                        System.out.println("Dime la categoria del producto a dar de alta");
                        String categoria = sc.nextLine();
                        System.out.println("Dime los ingredientes del producto a dar de alta");
                        String ingredientes = sc.nextLine();
                        System.out.println("Dime el NutriScore del producto a dar de alta");
                        String NutriScore = sc.nextLine();
                        gestorProductos = new GestorProductos();
                        gestorProductos.altaProducto(codigoBarra, nombre, marca, cantidad, categoria, ingredientes, NutriScore);
                    break;
                case "4":

                    break;
                case "5":
                    System.out.println(gestorProductos.toString());

                    break;
                case "6":

                    break;
                case "7":

                    break;
                case "8":

                    break;
                case "0":
                    System.out.println("Has salido");
                    break;

                default:
                    System.out.println("Ha ocurrido un error");
                    break;
            }
        } while (!opcion.equals("0"));

    }

}
