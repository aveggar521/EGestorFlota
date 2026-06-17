package app;

import java.util.ArrayList;
import java.util.List;

public class Flota {
  private List<Camion> camiones;

  public Flota() {
    this.camiones = new ArrayList<>();
  }

  public List<Camion> getCamiones() {
    return camiones;
  }

  public void agregarCamion(Camion camion) {
    camiones.add(camion);
  }

  public List<Camion> buscarCamionesPorCargaMax(double pesoMinimo) {
    List<Camion> resultado = new ArrayList<>();

    for (Camion c : camiones) {
      if (c.getCapacidadMaximoPeso() >= pesoMinimo) {
        resultado.add(c);
      }
    }
    return resultado;
  }
}
