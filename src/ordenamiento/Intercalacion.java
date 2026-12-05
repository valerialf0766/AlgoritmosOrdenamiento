package ordenamiento;

import java.util.Scanner; // Para leer datos del teclado

/**
 * Intercalación: une dos arreglos ya ordenados en un tercero también ordenado.
 * Solo usa variables primitivas y arreglos.
 */
public class Intercalacion {

    /**
     * Sirve para probar la intercalación por separado, sin pasar por el menú.
     */
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        ejecutar(new Scanner(System.in));
    }

    /**
     * Captura los dos arreglos, los une y muestra el resultado.
     * Se llama desde el menú principal usando el mismo Scanner.
     *
     * @param sc lector del teclado
     */
    public static void ejecutar(Scanner sc) {
        System.out.println("Primer arreglo");
        int[] a = capturar(sc);     // a: primer arreglo ordenado
        System.out.println("Segundo arreglo");
        int[] b = capturar(sc);     // b: segundo arreglo ordenado
        int[] c = intercalar(a, b); // c: resultado de unir a y b
        Main.mostrar("Primer arreglo", a);
        Main.mostrar("Segundo arreglo", b);
        Main.mostrar("Intercalados (ascendente)", c);
    }

    /**
     * Pide de 8 a 10 datos entre 0 y 100, capturados en orden ascendente,
     * y los regresa en un arreglo.
     *
     * @param sc lector del teclado
     * @return arreglo capturado, ya en orden ascendente
     */
    static int[] capturar(Scanner sc) {
        int n = Main.leerEnRango(sc, "Cantidad de datos", 8, 10); // n: cantidad de datos
        int[] datos = new int[n];
        // Captura cada dato; no puede ser menor que el anterior para que quede ordenado
        for (int i = 0; i < n; i++) {
            int minimo = (i == 0) ? 0 : datos[i - 1]; // minimo: el dato anterior (o 0 en el primero)
            datos[i] = Main.leerEnRango(sc, "Dato " + (i + 1) + " (en orden ascendente)", minimo, 100);
        }
        return datos;
    }

    /**
     * Une los arreglos a y b conservando el orden ascendente.
     *
     * @param a primer arreglo ordenado
     * @param b segundo arreglo ordenado (puede tener otro tamaño)
     * @return nuevo arreglo con todos los datos ordenados
     */
    static int[] intercalar(int[] a, int[] b) {
        int[] c = new int[a.length + b.length]; // c: arreglo resultado
        int i = 0; // i: posición actual en a
        int j = 0; // j: posición actual en b
        int k = 0; // k: posición actual en c
        // Compara mientras haya datos en ambos arreglos y copia el menor
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                c[k++] = a[i++];
            } else {
                c[k++] = b[j++];
            }
        }
        // Copia lo que sobre de a
        while (i < a.length) {
            c[k++] = a[i++];
        }
        // Copia lo que sobre de b
        while (j < b.length) {
            c[k++] = b[j++];
        }
        return c;
    }
}