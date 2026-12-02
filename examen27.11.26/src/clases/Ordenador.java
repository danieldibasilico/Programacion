package clases;

public class Ordenador {
    private int codigo;
    private String marca;
    private String modelo;
    private boolean disponible;

    public Ordenador(int codigo, String marca, String modelo, boolean disponible) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.disponible = disponible;
    }
    public Ordenador(int codigo, String marca, String modelo) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
       
    }

    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public boolean isDisponible() {
        return disponible;
    }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}




