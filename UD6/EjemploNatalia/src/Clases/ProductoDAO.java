package Clases;


public class ProductoDAO {

    private Producto[] productos;

    public ProductoDAO() {

        productos = new Producto[10];

        productos[0] = new Producto(
                "3017624010701",
                "Crema de cacao",
                "Ferrero",
                "400 g",
                "Dulces",
                "Azucar, aceite vegetal, cacao, avellanas",
                "E"
        );

        productos[1] = new Producto(
                "5449000000996",
                "Coca-Cola",
                "Coca-Cola",
                "330 ml",
                "Bebidas",
                "Agua carbonatada, azucar, colorante",
                "E"
        );

        productos[2] = new Producto(
                "8410076470010",
                "Leche entera",
                "Pascual",
                "1 litro",
                "Lacteos",
                "Leche de vaca",
                "A"
        );

        productos[3] = new Producto(
                "8410090000015",
                "Aceite de oliva",
                "Carbonell",
                "1 litro",
                "Aceites",
                "Aceite de oliva",
                "A"
        );

        productos[4] = new Producto(
                "5000159484695",
                "Chocolate con leche",
                "Milka",
                "100 g",
                "Dulces",
                "Azucar, manteca de cacao, leche, cacao",
                "E"
        );

        productos[5] = new Producto(
                "8410199000012",
                "Arroz redondo",
                "SOS",
                "1 kg",
                "Cereales",
                "Arroz",
                "A"
        );

        productos[6] = new Producto(
                "8410261000018",
                "Yogur natural",
                "Danone",
                "125 g",
                "Lacteos",
                "Leche y fermentos lacticos",
                "A"
        );

        productos[7] = new Producto(
                "8410500000014",
                "Galletas Maria",
                "Fontaneda",
                "800 g",
                "Galletas",
                "Harina, azucar, aceite vegetal",
                "D"
        );

        productos[8] = new Producto(
                "8410111000019",
                "Macarrones",
                "Gallo",
                "500 g",
                "Pasta",
                "Semola de trigo duro",
                "A"
        );

        productos[9] = new Producto(
                "8410200000013",
                "Tomate frito",
                "Orlando",
                "350 g",
                "Conservas",
                "Tomate, aceite, azucar y sal",
                "C"
        );
    }
    //  new ArraysList<Producto> = new ArrrayList(Arrays.asList(arrayestatico)); 

    // Buscar un producto por su codigo de barras
    public Producto consultarProducto(String codigoBarras) {

        for (int i = 0; i < productos.length; i++) {

            if (productos[i].getCodigoBarras().equals(codigoBarras)) {
                return productos[i];
            }
        }

        return null;
    }

    // Devolver todos los productos disponibles
    public Producto[] consultarTodos() {
      

        return productos; 
    }

    // Buscar productos por nombre
    public Producto[] consultarPorNombre(String nombre) {

        Producto[] encontrados = new Producto[productos.length];
        int contador = 0;

        for (int i = 0; i < productos.length; i++) {

            if (productos[i].getNombre().toLowerCase()
                    .contains(nombre.toLowerCase())) {

                encontrados[contador] = productos[i];
                contador++;
            }
        }

        // Crear un array con el tamaño exacto de los resultados
        Producto[] resultado = new Producto[contador];

        for (int i = 0; i < contador; i++) {
            resultado[i] = encontrados[i];
        }

        return resultado;
    }
}