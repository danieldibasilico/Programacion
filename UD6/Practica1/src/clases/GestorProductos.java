package clases;

public class GestorProductos {

    private Producto productos;
    private int numProductos;



    public boolean altaProducto(Producto[] productos, String codigodeBarras, String nombre, String marca, int cantidad, String categoria, String[] ingredientes, char nutriScore){
      for(int i=0;i<productos.length;i++){
        if (productos[i] != null) {
            if (codigodeBarras.equalsIgnoreCase(productos[i].getCodigoBarras())) {
                this.productos = new Producto(codigodeBarras, nombre, marca, cantidad, categoria, ingredientes, nutriScore);
                return true;
            }
            
        }
      }


        return false;

    }




    
}
