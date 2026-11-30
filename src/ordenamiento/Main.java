package ordenamiento;

import java.util.Scanner;

/**
 * Programa que contiene la implementación de los algoritmos de ordenamiento.
 * Solo se usan variables primitivas y arreglos.
 */
public class Main {

    /**
     * Pide un número entero y lo repite hasta que esté dentro del rango.
     * También evita que el programa truene si el usuario escribe letras.
     *
     * @param sc      lector del teclado
     * @param mensaje texto que se muestra al pedir el dato
     * @param min     valor mínimo permitido
     * @param max     valor máximo permitido
     * @return un número entero válido entre min y max
     */
    public static int leerEnRango(Scanner sc, String mensaje, int min, int max) {
        int numero = 0;          // valor que se va a devolver
        boolean valido = false;  // bandera: true cuando el dato ya es correcto

        // Se repite mientras el dato no sea válido
        do {
            System.out.print(mensaje + " (" + min + "-" + max + "): ");
            if (sc.hasNextInt()) { // ¿lo que escribió es un entero?
                numero = sc.nextInt();
                if (numero >= min && numero <= max) {
                    valido = true;
                } else {
                    System.out.println("Dato fuera de rango, intente de nuevo.");
                }
            } else {
                System.out.println("Eso no es un número entero, intente de nuevo.");
                sc.next(); // descarta lo que escribió para no ciclarse
            }
        } while (!valido);

        return numero;
    }

    /**
     * Captura la cantidad de datos indicada, cada uno entre 0 y 100.
     *
     * @param sc       lector del teclado
     * @param cantidad cuántos datos se van a capturar
     * @return arreglo con los datos capturados
     */
    public static int[] capturarDatos(Scanner sc, int cantidad) {
        int[] datos = new int[cantidad]; // arreglo donde se guardan los datos
        // Se recorre cada casilla pidiendo un dato al usuario
        for (int i = 0; i < cantidad; i++) {
            datos[i] = leerEnRango(sc, "Dato " + (i + 1), 0, 100);
        }
        return datos;
    }

    /**
     * Muestra los datos del arreglo en una sola línea.
     *
     * @param titulo texto que se imprime antes de los datos
     * @param datos  arreglo que se va a mostrar
     */
    public static void mostrar(String titulo, int[] datos) {
        System.out.print(titulo + ": ");
        // Se imprime cada elemento separado por un espacio
        for (int i = 0; i < datos.length; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println(); // salto de línea al terminar
    }

    /** Imprime las opciones del menú principal. */
    public static void mostrarMenu() {
        System.out.println("\n===== ALGORITMOS DE ORDENAMIENTO =====");
        System.out.println("1. Burbuja (con bandera)");
        System.out.println("2. Sacudida");
        System.out.println("3. Inserción directa");
        System.out.println("4. Shell (15 datos)");
        System.out.println("5. Montículo");
        System.out.println("6. Intercalación de archivos");
        System.out.println("0. Salir");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion; // opción elegida en el menú (0 = salir)

        // Menú cíclico: se repite hasta que el usuario elige 0
        do {
            mostrarMenu();
            opcion = leerEnRango(sc, "Elija una opción", 0, 6);

            if (opcion >= 1 && opcion <= 5) {
                // Shell pide exactamente 15 datos; los demás, entre 8 y 10
                int cantidad = (opcion == 4) ? 15 : leerEnRango(sc, "Cantidad de datos", 8, 10);
                int[] datos = capturarDatos(sc, cantidad); // datos a ordenar
                mostrar("Antes", datos);

                // Se llama al algoritmo elegido; cada uno ordena el mismo arreglo
                switch (opcion) {
                    case 1:
                        Burbuja.ordenar(datos);
                        break;
                    case 2:
                        Sacudida.ordenar(datos);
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