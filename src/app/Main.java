package app;

public class Main {
  public static void main(String[] args) {
    IEntradaSalida consola = new Consola();
    Flota flota = new Flota();

    GestorFlota gestorFlota = new GestorFlota(flota, consola);

    gestorFlota.ejecutar();
  }
}
