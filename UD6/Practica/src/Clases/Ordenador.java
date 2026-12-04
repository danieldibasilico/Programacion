package Clases;

public class Ordenador {

        private int codigo;
        private String marca;
        private String modelo;
        private boolean disponible;



        public Ordenador(int codigo, String marca, String modelo, boolean disponible) {
            this.codigo = codigo;
            this.marca = marca;
            this.modelo = modelo;
            this.disponible = true;
        }

        public Ordenador(int codigo, String marca, String modelo) {
            this.codigo = codigo;
            this.marca = marca;
            this.modelo = modelo;
        }

        @Override
        public String toString() {
            return "Ordenador [codigo=" + codigo + ", marca=" + marca + ", modelo=" + modelo + ", disponible="
                    + disponible + "]";
        }

        public int getCodigo() {
            return codigo;
        }
}
