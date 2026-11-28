package ordenamiento;

import java.util.Scanner;

/**
 * Programa que contiene la implementación de los algoritmos de ordenamiento.
 * Solo se usan variables primitivas y arreglos.
 */
public class Main {

    /** Pide un número y lo repite hasta que esté dentro del rango. */
    public static int leerEnRango(Scanner sc, String mensaje, int min, int max) {
        int numero;
        do {
            System.out.print(mensaje + " (" + min + "-" + max + "): ");
            numero = sc.nextInt();
            if (numero < min || numero > max) {
                System.out.println("Dato fuera de rango, intente de nuevo.");
            }
        } while (numero < min || numero > max);
        return numero;
    }

    /** Captura la cantidad de datos indicada, cada uno entre 0 y 100. */
    public static int[] capturarDatos(Scanner sc, int cantidad) {
        int[] datos = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            datos[i] = leerEnRango(sc, "Dato " + (i + 1), 0, 100);
        }
        return datos;
    }

    /** Muestra los datos del arreglo en una sola línea. */
    public static void mostrar(String titulo, int[] datos) {
        System.out.print(titulo + ": ");
        for (int i = 0; i < datos.length; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
    }

    public static void mostrarMenu() {
        System.out.println("\n===== ALGORITMOS DE ORDENAMIENTO =====");
        System.out.println("1. Burbuja (con bandera)");
        System.out.println("2. Sacudida");
        System.out.println("3. Inserción directa");
        System.out.println("4. Shell (13 datos)");
        System.out.println("5. Montículo");
        System.out.println("6. Intercalación de archivos");
        System.out.println("0. Salir");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEnRango(sc, "Elija una opción", 0, 6);

            if (opcion >= 1 && opcion <= 5) {
                // Shell pide 13 datos; los demás, entre 8 y 10
                int cantidad = (opcion == 4) ? 13 : leerEnRango(sc, "Cantidad de datos", 8, 10);
                int[] datos = capturarDatos(sc, cantidad);
                mostrar("Antes", datos);

                switch (opcion) {
                    case 1:
                        // TODO: Burbuja.ordenar(datos);
                        System.out.println("Burbuja pendiente.");
                        break;
                    case 2:
                        // TODO: Sacudida.ordenar(datos);
                        System.out.println("Sacudida pendiente.");
                        break;
                    case 3:
                        // TODO: InsercionDirecta.ordenar(datos);
                        System.out.println("Inserción directa pendiente.");
                        break;
                    case 4:
                        // TODO: Shell.ordenar(datos);
                        System.out.println("Shell pendiente.");
                        break;
                    case 5:
                        // TODO: Monticulo.ordenar(datos);
                        System.out.println("Montículo pendiente.");
                        break;
                }
                mostrar("Después (ascendente)", datos);
            } else if (opcion == 6) {
                // TODO: Intercalacion.ejecutar();
                System.out.println("Intercalación de archivos pendiente.");
            }
        } while (opcion != 0);

        System.out.println("Programa terminado.");
        sc.close();
    }
}