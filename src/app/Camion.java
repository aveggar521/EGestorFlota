package app;

import java.util.ArrayList;
import java.util.List;

public class Camion {
  private String matricula;
  private String modelo;
  private double capacidadMaximoPeso;
  private Motor motor;
  private List<Paquete> carga;

  public Camion(String matricula, String modelo, double capacidadMaximoPeso, int caballosMotor, double consumoMedio) {
    this.matricula = matricula;
    this.modelo = modelo;
    this.capacidadMaximoPeso = capacidadMaximoPeso;
    this.motor = new Motor(caballosMotor, consumoMedio);
    this.carga = new ArrayList<>();
  }

  public double getCapacidadMaximoPeso() {
    return capacidadMaximoPeso;
  }

  public String getMatricula() {
    return matricula;
  }

  public String getModelo() {
    return modelo;
  }

  public List<Paquete> getCarga() {
    return carga;
  }

  public boolean cargarPaquete(Paquete paquete) {
    if (calcularPesoActual() + paquete.getPeso() > capacidadMaximoPeso) {
      return false;
    } else {
      carga.add(paquete);
    }
    return true;
  }

  public double calcularPesoActual() {
    double total = 0;
    for (Paquete c : carga) {
      total += c.getPeso();
    }
    return total;
  }

  public double realizarViaje(double distanciaKms) {
    motor.actualizarKilometros(distanciaKms);
    double litros = (distanciaKms * motor.getConsumoMedio() / 100);
    return litros;
  }
}
