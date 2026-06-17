package app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Consola implements IEntradaSalida {

  Scanner sc = new Scanner(System.in);

  @Override
  public void imprimir(String t) {
    System.out.print(t);
  }

  @Override
  public void imprimirLinea(String t) {
    System.out.println(t);
  }

  @Override
  public String leerTexto(String t) {
    imprimirLinea(t);
    return sc.nextLine();
  }

  @Override
  public int leerEntero(String t) {
    while (true) {
      imprimirLinea(t);
      try {
        int numero = sc.nextInt();
        sc.nextLine();
        return numero;
      } catch (InputMismatchException e) {
        sc.nextLine();
        imprimirLinea("Introduce un número entero");
      }
    }
  }

  @Override
  public double leerDouble(String t) {
    while (true) {
      imprimirLinea(t);
      try {
        double numero = sc.nextDouble();
        sc.nextLine();
        return numero;
      } catch (InputMismatchException e) {
        sc.nextLine();
        imprimirLinea("Error. Introduce un numero.");
      }
    }
  }

  @Override
  public void mostrarMenu() {
    imprimirLinea("--- MENÚ GESTIÓN DE FLOTA ---");
    imprimirLinea("1. Dar de alta un camión");
    imprimirLinea("2. Cargar paquete en un camión");
    imprimirLinea("3. Buscar camiones por carga máxima");
    imprimirLinea("4. Salir");
  }

  @Override
  public void pausa() {
    imprimirLinea("Pulsa intro para continuar...");
    sc.nextLine();
  }

  @Override
  public void limpiarPantalla() {
    imprimirLinea("\n".repeat(50));
  }
}
