package modelo;

import clases.Cliente;

public class DAOCliente {

    private static Cliente[] clientes;

    public static Cliente[] devolverClientes(){

        if (clientes != null) {
            //crear array
            int contador =0;
            clientes[contador] =  new Cliente(String.valueOf(contador++), "nombre"+contador, "email" + contador);
            clientes[contador] =  new Cliente(String.valueOf(contador++), "nombre"+contador, "email" + contador);
            clientes[contador] =  new Cliente(String.valueOf(contador++), "nombre"+contador, "email" + contador);
            }

        return clientes;
        
    }



    
}
