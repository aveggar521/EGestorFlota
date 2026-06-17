package app;

public class Motor {
  private int caballos;
  private double kilometros;
  private double consumoMedio;

  public Motor(int caballos, double consumoMedio) {
    this.caballos = caballos;
    this.consumoMedio = consumoMedio;
  }

  public int getCaballos() {
    return caballos;
  }

  public double getKilometros() {
    return kilometros;
  }

  public double getConsumoMedio() {
    return consumoMedio;
  }

  public void actualizarKilometros(double kms) {
    this.kilometros += kms;
  }
}
