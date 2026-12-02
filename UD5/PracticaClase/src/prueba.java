import java.util.Scanner;

public class prueba {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean comprobado = false;
        String opcion = "";
        System.out.println("Dime el tamaño del array");
        String tamano = sc.nextLine();
        producto[] objetos = new producto[Integer.parseInt(tamano)];

        do {
            System.out.println("1. registrar producto");
            System.out.println("2. mostrar catalogo");
            System.out.println("3. calcular precio medio");
            System.out.println("4. buscar producto");
            System.out.println("5. salir");
            System.out.println("Seleccione una opcion");
            opcion = sc.nextLine();
            comprobado = comprobarNumero(opcion);
            if (comprobado == true) {
                switch (opcion) {
                    case "1":
                        registrarProducto(objetos);
                        break;
                    case "2":
                        System.out.println("Catalogo de productos: ");
                        if (objetos[0] == null) {
                            System.out.println("SIN PRODUCTOS");
                        } else {

                            for (int i = 0; i < objetos.length; i++) {
                                if (!(objetos[i] == null)) {
                                    System.out.println("Ficha [" + objetos[i].getNombre().toUpperCase().charAt(0)
                                            + "] - Nombre: " + objetos[i].getNombre().toUpperCase() + " Precio: "
                                            + objetos[i].getPrecio() + "Euros");
                                }
                            }
                        }
                        break;

                    case "3":
                        double resultado = 0;
                        int contador = 0;
                        if (objetos[0] == null) {
                            System.out.println("Precio: SIN PRODUCTOS");
                        } else {
                            for (int i = 0; i < objetos.length; i++) {
                                if (!(objetos[i] == null)) {
                                    resultado = objetos[i].getPrecio() + resultado;
                                    contador++;
                                }
                            }
                            resultado = (resultado / contador);
                            System.out.println("Precio medio = " + resultado);
                        }
                        break;

                    case "4":
                        String busqueda;
                        if (objetos[0] == null) {
                            System.out.println("Busqueda: SIN PRODUCTOS");
                        } else {
                            System.out.println("Dime el nombre del producto a buscar");
                            busqueda = sc.nextLine();
                            busqueda.toUpperCase();
                            for (int i = 0; i < objetos.length; i++) {
                                if (objetos[i].getNombre().equals(busqueda)) {
                                    System.out.println(
                                            "Producto encontrado: " + objetos[i].getNombre() + " En el numero:"
                                                    + (i + 1));
                                    break;
                                }
                            }
                        }
                        break;

                    case "5":
                        System.out.println("has salido");
                        break;

                    default:
                        System.out.println("fallo");
                        break;
                }
            }
        } while (!opcion.equals("5"));

    }

    public static void registrarProducto(producto[] objeto) {
        String nombre;
        double precio;
        producto clave = new producto();
        System.out.println("nombre del producto");
        nombre = sc.nextLine();
        clave.setNombre(nombre);
        System.out.println("precio del producto");
        precio = Double.parseDouble(sc.nextLine());
        clave.setPrecio(precio);
        for (int i = 0; i < objeto.length; i++) {
            if (objeto[i] == null) {
                objeto[i] = clave;
                return;
            }
        }

    }

    static boolean comprobarNumero(String opcion) {
        try {
            int opcionComprobada = Integer.parseInt(opcion);
            if (opcionComprobada >= 0 && opcionComprobada <= 5) {
                return true;
            } else {
                System.out.println("ERROR: Seleccion 1-5");
            }
        } catch (Exception e) {
            System.out.println("ERROR DE DATO: Introduzca un decimal");
        }
        return false;

    }
}