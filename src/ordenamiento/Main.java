package ordenamiento;

import java.util.Scanner;

/**
 * Programa de consola que contiene la implementación de los algoritmos de ordenamiento.
 * Solo se usan variables primitivas y arreglos estáticos (sin colecciones dinámicas ni funciones de ordenamiento del lenguaje).
 */
public class Main {

    /**
     * Pide un número y repite la pregunta hasta que esté dentro del rango permitido.
     *
     * @param sc      lector del teclado
     * @param mensaje texto que se le muestra al usuario
     * @param min     valor mínimo permitido
     * @param max     valor máximo permitido
     * @return el número válido capturado
     */
    public static int leerEnRango(Scanner sc, String mensaje, int min, int max) {
        int numero; // número que escribe el usuario
        // El do-while pregunta al menos una vez y repite mientras esté fuera de rango
        do {
            System.out.print(mensaje + " (" + min + "-" + max + "): ");
            numero = sc.nextInt();
            if (numero < min || numero > max) {
                System.out.println("Dato fuera de rango, intente de nuevo.");
            }
        } while (numero < min || numero > max);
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
        // Ciclo que pide un dato por cada posición del arreglo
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
        // Recorre el arreglo de la primera a la última posición
        for (int i = 0; i < datos.length; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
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

    /**
     * Menú cíclico: se repite hasta que el usuario elige 0 (salir).
     * Cada vez que se elige un algoritmo se capturan datos nuevos.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion; // opción elegida en el menú

        do {
            mostrarMenu();
            opcion = leerEnRango(sc, "Elija una opción", 0, 6);

            if (opcion >= 1 && opcion <= 5) {
                // Shell pide exactamente 15 datos; los demás métodos, entre 8 y 10
                int cantidad = (opcion == 4) ? 15 : leerEnRango(sc, "Cantidad de datos", 8, 10);
                int[] datos = capturarDatos(sc, cantidad);
                mostrar("Antes", datos);

                // Se llama al algoritmo elegido; todos ordenan el mismo arreglo
                switch (opcion) {
                    case 1:
                        Burbuja.ordenar(datos);
                        break;
                    case 2:
                        Sacudida.ordenar(datos);
                        break;
                    case 3:
                        InsercionDirecta.ordena(datos);
                        break;
                    case 4:
                        Shell.ordenar(datos);
                        break;
                    case 5:
                        Monticulo.ordenar(datos);
                        break;
                }
                mostrar("Después (ascendente)", datos);
            } else if (opcion == 6) {
                // La intercalación captura sus propios arreglos
                Intercalacion.main(null);
            }
        } while (opcion != 0);

        System.out.println("Programa terminado.");
        sc.close();
    }
}
