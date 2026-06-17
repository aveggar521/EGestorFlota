package app;

public class Paquete {
  private String codigo;
  private String descripcion;
  private double peso;

  public Paquete(String codigo, String descripcion, double peso) {
    this.codigo = codigo;
    this.descripcion = descripcion;
    this.peso = peso;
  }

  public String getCodigo() {
    return codigo;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public double getPeso() {
    return peso;
  }

}
