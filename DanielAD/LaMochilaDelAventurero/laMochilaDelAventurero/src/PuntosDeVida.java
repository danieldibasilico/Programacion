public class PuntosDeVida {
  public static void main(String[] args) throws Exception{
      int vida = 100;

      System.out.println("¡Comienza la aventura!");
      System.out.println("tu vida actual es " + vida);
      vida -= 25;
      System.out.println("despues del ataque del enemigo tu vida actual es: " + vida);
      vida += 15;
      System.out.println("despues de tomarte la pocion tu vida actual es: " + vida);
      vida -= 40;
      System.out.println("despues del ataque del enemigo tu vida actual es: " + vida);
      vida += 20;
      System.out.println("despues de tomarte la pocion tu vida actual es: " + vida);

  }
}