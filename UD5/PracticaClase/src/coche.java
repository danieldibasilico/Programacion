public class coche {

    private String matricula;
    private double precio;
    private int puertas;
    private String color;
    

        public String getMatricula() {
        return matricula;
    }


    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }


    public double getPrecio() {
        return precio;
    }


    public void setPrecio(double precio) {
        this.precio = precio;
    }


    public int getPuertas() {
        return puertas;
    }


    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }


    public String getColor() {
        return color;
    }


    public void setColor(String color) {
        this.color = color;
    }


        public void descuento(){
            if (this.color.equalsIgnoreCase("BLANCO")) {
                 this.precio = precio -500;
            }
        }


}
