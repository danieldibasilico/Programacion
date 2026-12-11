package modelo;

import clases.Cliente;

public class DAOCliente {

    private static Cliente[] clientes;
    private static final int MAX =3;

    public static Cliente[] devolverClientes(){

        if (clientes == null) {
            //crear array
            int contador =0;
            clientes = new Cliente[MAX];
            clientes[contador] =  new Cliente(String.valueOf(contador++), "nombre"+contador, "email" + contador);
            clientes[contador] =  new Cliente(String.valueOf(contador++), "nombre"+contador, "email" + contador);
            clientes[contador] =  new Cliente(String.valueOf(contador++), "nombre"+contador, "email" + contador);
            }

        return clientes;
        
    }



    
}
