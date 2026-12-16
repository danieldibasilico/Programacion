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
        for (int i = 0; i < 5; i++) {
            gestorProductos.altaProducto(("2000" + i), ("Nombre:" + i), ("Marca:" + i), ("Cantidad:" + i),
                    ("Categoria:" + i), ("Ingrediente:" + i), ("Nutriscore:" + i));
        }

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
                    if (gestorProductos.consultarProducto(codigoBarra) == null) {
                        if (productos.consultarProducto(codigoBarra) != null) {
                            if (gestorProductos.altaProducto(codigoBarra, nombre, marca, cantidad, categoria,
                                    ingredientes,
                                    NutriScore) == true) {
                                System.out.println("Producto registrado con exito en Gestor");
                            } else {
                                System.out.println("===FALLO EN EL REGISTRO===");
                                System.out.println("No se ha podido realizar el registro");
                            }
                        } else {
                            System.out.println("===FALLO EN EL REGISTRO===");
                            System.out.println("Producto no registrado en el DAO");
                        }
                    } else {
                        System.out.println("===FALLO EN EL REGISTRO===");
                        System.out.println("Codigo de barra ya registrado");
                    }

                    break;
                case "4":
                    System.out.println("Dime el codigo de barras del producto a buscar");
                    codigoBarra = sc.nextLine();
                    if ((encontrado = gestorProductos.consultarProducto(codigoBarra)) != null) {
                        System.out.println("PRODUCTO ENCONTRADO ");
                        System.out.println(encontrado.toString());
                    } else {
                        System.out.println("No se ha encontrado el producto");
                    }

                    break;
                case "5":
                    muestra = gestorProductos.consultarTodos();
                    for (int i = 0; i < muestra.length; i++) {
                        if (muestra[i] != null) {
                            System.out.println(muestra[i].toString());
                        }
                    }

                    break;
                case "6":
                    System.out.println("Codigo del producto a modificar");
                    codigoBarra = sc.nextLine();
                    System.out.println("¿Que desea modificar del producto?");
                    System.out.println("1. Nombre");
                    System.out.println("2. marca");
                    System.out.println("3. cantidad");
                    System.out.println("4. categoria");
                    System.out.println("5. Ingrediente");
                    System.out.println("6. NutriScore");
                    String opcionModificar = sc.nextLine();
                    System.out.println("Indique el nuevo dato a introducir:");
                    String modificador = sc.nextLine();
                    gestorProductos.modificarProducto(codigoBarra, opcionModificar, modificador);
                    System.out.println("Producto modificado correctamente");
                    break;
                case "7":
                    System.out.println("Codigo del producto a eliminar");
                    codigoBarra = sc.nextLine();
                    gestorProductos.borrarProducto(codigoBarra);

                    break;
                case "8":
                    System.out.println("Numero de productos: " + gestorProductos.contarProductos());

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
