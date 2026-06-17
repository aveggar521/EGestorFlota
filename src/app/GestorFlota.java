package app;

import java.util.List;

public class GestorFlota {
  private Flota flota;
  private IEntradaSalida consola;

  public GestorFlota(Flota flota, IEntradaSalida consola) {
    this.flota = new Flota();
    this.consola = new Consola();
  }

  public void ejecutar() {
    int opcion = 0;
    do {
      consola.mostrarMenu();
      opcion = consola.leerEntero("Elige una opcion (1 - 4).");
      switch (opcion) {
        case 1 -> {
          altaCamion();
          consola.pausa();
        }

        case 2 -> {
          cargarPaqueteEnCamion();
          consola.pausa();
        }

        case 3 -> {
          buscarPorCargaMax();
          consola.pausa();
        }

        case 4 -> consola.limpiarPantalla();
      }

    } while (opcion != 4);
  }

  private void altaCamion() {
    String matricula = consola.leerTexto("Introduce la matrícula: ");
    String modelo = consola.leerTexto("Introduce el modelo: ");
    double capacidadPeso = consola.leerDouble("Introduce la capacidad máxima de peso: ");
    int caballos = consola.leerEntero("Introduce los caballos del camión: ");
    double consumoMedio = consola.leerDouble("Introduce el consumo medio del camión: ");
    Camion camion = new Camion(matricula, modelo, capacidadPeso, caballos, consumoMedio);

    flota.agregarCamion(camion);

    consola.imprimirLinea("Camión agregado con éxito");
  }

  private void cargarPaqueteEnCamion() {
    String matricula = consola.leerTexto("Introduce la matrícula del camión: ");
    boolean encontrado = false;
    for (Camion c : flota.getCamiones()) {
      if (c.getMatricula().equalsIgnoreCase(matricula)) {
        encontrado = true;

        String codigo = consola.leerTexto("Introduce un código para el paquete: ");
        String descripcion = consola.leerTexto("Introduce una descripción: ");
        double peso = consola.leerDouble("Introduce el peso: ");

        Paquete paquete1 = new Paquete(codigo, descripcion, peso);

        c.cargarPaquete(paquete1);
      }
    }
    if (!encontrado) {
      consola.imprimirLinea("Error: El camión no existe.");
    } else {
      consola.imprimirLinea("Paquete agregado con éxito.");
    }
  }

  private void buscarPorCargaMax() {
    double peso = consola.leerDouble("Introduce el peso: ");

    List<Camion> listaCamiones = flota.buscarCamionesPorCargaMax(peso);

    if (listaCamiones.isEmpty()) {
      consola.imprimirLinea("Error: no existen camiones con ese peso.");
    } else {
      consola.imprimirLinea("--- CAMIONES ENCONTRADOS ---");
      for (Camion c : listaCamiones) {
        consola.imprimirLinea("- Matrícula: " + c.getMatricula() + "\n- Modelo: " + c.getModelo());
      }
    }
  }
}
