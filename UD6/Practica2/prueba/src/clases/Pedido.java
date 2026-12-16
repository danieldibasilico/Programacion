package clases;

import java.time.LocalDate;

public class Pedido {
    private int numero;
    private Cliente cliente;
    private LocalDate fecha;
    private LineaPedido[] lineaPedido;
    private int numLineas;
    private final int TOTAL = 10;
    private static int contador = 0;

    public Pedido(Cliente cliente) {
        this.numero = contador++;
        this.cliente = cliente;
        this.fecha = LocalDate.now();
        this.lineaPedido = new LineaPedido[TOTAL];
    }

    public Pedido(Cliente cliente, LocalDate fecha) {
        this.numero = contador++;
        this.cliente = cliente;
        this.fecha = fecha;
        this.lineaPedido = new LineaPedido[TOTAL];
    }

    public boolean ayadirProducto(Producto_practica2 producto, int cantiad) {

        for (LineaPedido p : lineaPedido) {
            if (lineaPedido == null) {
                if (p.tieneProducto(null)) {
                    p.incrementarCantidad(cantiad);
                    return true;
                }
            }
        }
        for (int i = 0; i < lineaPedido.length; i++) {
            if (lineaPedido[i] == null) {
                lineaPedido[numLineas++] = new LineaPedido(producto, cantiad);
                return true;
            }
        }
        return false;

    }

    public boolean eliminarProducto(String codigoProducto) {
        for (int i = 0; i < lineaPedido.length; i++) {
            if (lineaPedido[i] != null) {
                if (lineaPedido[i].tieneProducto(codigoProducto)) {
                    lineaPedido[i] = null;
                    numLineas--;
                    return true;

                }

            }

        }
        return false;
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (LineaPedido l : lineaPedido) {
            if (l != null)
                subtotal += l.calcularSubtotal();

        }
        return subtotal;

    }

    public double calcularTotal() {
        double total = 0;
        for (LineaPedido l : lineaPedido) {
            if (l != null)
                total += l.calcularTotal();

        }

        return total;

    }

    public String mostrarPedido() {
        StringBuilder sb = new StringBuilder();

        sb.append("numero de pedido");
        sb.append(numero + "\n");
        sb.append("Fecha de pedido");
        sb.append(fecha + "\n");
        sb.append("Datos de cliente");
        sb.append(cliente + "\n");
        sb.append("Relacion de productos" + "\n");
        for (LineaPedido l : lineaPedido) {
            if (l != null) {
                sb.append(l + "\n");
            }
        }
        sb.append("subtotal");
        sb.append(calcularSubtotal() + "\n");
        sb.append("Iva total");
        sb.append(calcularSubtotal() + "\n");
        sb.append("Importe final");
        sb.append(calcularTotal() + "\n");

        return sb.toString();
    }

}
