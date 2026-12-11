package principal;

import clases.Producto;

import java.time.LocalDate;

import clases.Cliente;
import clases.Pedido;
import modelo.DAOCliente;
import modelo.DAOProductos;

public class Tienda {
    public static void main(String[] args) throws Exception {

        Cliente[] clientes = DAOCliente.devolverClientes();
        Producto[] productos = DAOProductos.devolverProductos();


        Pedido[] pedidos = new Pedido[4];
        pedidos[0] =new Pedido(clientes[0]);
        pedidos[1] =new Pedido(clientes[0], LocalDate.of(2026, 12, 11));






        pedidos[0].ayadirProducto(productos[0], 3);
        pedidos[0].ayadirProducto(new Producto("4","pan", 0.80, 4), 4);
        System.out.println("*************");
        motrarPedido(pedidos);
        pedidos[0].ayadirProducto(new Producto("4","pan", 0.80, 4), 4);

        
    }

    public static void motrarPedido(Pedido[] pedidos){
        for(int i=0;i<pedidos.length;i++){
            if(pedidos[i] != null){
                System.out.println(pedidos[i].mostrarPedido());
            }

        }

    }
}
