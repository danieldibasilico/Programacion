package principal;
import clases.Producto_practica2;

import java.time.LocalDate;

import clases.Cliente;
import clases.Pedido;
import modelo.DAOCliente;
import modelo.DAOProductos;

public class Tienda {
    public static void main(String[] args) throws Exception {

        Cliente[] clientes = DAOCliente.devolverClientes();
        Producto_practica2[] productos = DAOProductos.devolverProductos();

        Pedido[] pedidos = new Pedido[4];
        pedidos[0] = new Pedido(clientes[0]);
        pedidos[1] = new Pedido(clientes[0], LocalDate.of(2026, 12, 1));

        pedidos[0].ayadirProducto(productos[0], 3);
        pedidos[1].ayadirProducto(new Producto_practica2("4", "pan", 0.80, 4), 4);
        System.out.println("*************");
        pedidos[0].ayadirProducto(new Producto_practica2("4", "pan", 0.80, 4), 4);
        motrarPedido(pedidos);
    }

    public static void motrarPedido(Pedido[] pedidos) {
        for (int i = 0; i < pedidos.length; i++) {
            if (pedidos[i] != null) {
                System.out.println(pedidos[i].mostrarPedido());
            }

        }

    }
}
