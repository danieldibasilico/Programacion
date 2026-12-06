package principal;

import java.util.Scanner;

import clases.GestorProductos;
import clases.ProductosDAO;

public class App {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception {


            ProductosDAO productos;
            GestorProductos gestorProductos;
            String opcion = "";


            do{ 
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
                        System.out.println("Codigo de barras del producto a consultar");
                        String codigoBarra = sc.nextLine();
                        productos.consultarProducto(codigoBarra);
                        
                        break;
                    case "2":
                        
                        break;
                    case "3":
                        
                        break;
                    case "4":
                        
                        break;
                    case "5":
                        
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
            }while(!opcion.equals("0"));




    }



    




}
