package app;

public interface IEntradaSalida {
  public void imprimir(String t);

  public void imprimirLinea(String t);

  public String leerTexto(String t);

  public int leerEntero(String t);

  public double leerDouble(String t);

  public void mostrarMenu();

  public void pausa();

  public void limpiarPantalla();
}
