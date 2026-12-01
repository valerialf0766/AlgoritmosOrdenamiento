package ordenamiento;

import java.util.Scanner; // Para leer datos del teclado

/**
 * Intercalación: une dos arreglos ya ordenados en un tercero también ordenado.
 * Solo usa variables primitivas y arreglos.
 */
public class Intercalacion {

    /**
     * Función principal: captura los dos arreglos, los une y muestra el resultado.
     */
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Primer arreglo");
        int[] a = capturar(sc);  // a: primer arreglo ordenado
        System.out.println("Segundo arreglo");
        int[] b = capturar(sc);  // b: segundo arreglo ordenado
        int[] c = intercalar(a, b); // c: resultado de unir a y b
        System.out.print("Orden ascendente:");
        // Recorre el resultado para mostrarlo
        for (int i = 0; i < c.length; i++) System.out.print(" " + c[i]);
        System.out.println();
    }

    /**
     * Pide de 8 a 10 datos en orden ascendente y los regresa en un arreglo.
     *
     * @param sc lector del teclado
     * @return arreglo capturado, ya en orden ascendente
     */
    static int[] capturar(Scanner sc) {
        int n; // cantidad de datos
        // Repite hasta que la cantidad sea válida (de 8 a 10)
        do {
            System.out.print("Cantidad de datos (8 a 10): ");
            n = sc.nextInt();
        } while (n < 8 || n > 10);
        int[] datos = new int[n];
        // Captura cada dato
        for (int i = 0; i < n; i++) {
            System.out.print("Dato " + (i + 1) + ": ");
            datos[i] = sc.nextInt();
            // Vuelve a pedir el dato si es menor que el anterior, para que quede ordenado
            while (i > 0 && datos[i] < datos[i - 1]) {
                System.out.print("Debe ser >= " + datos[i - 1] + ": ");
                datos[i] = sc.nextInt();
            }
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
            if (a[i] <= b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        // Copia lo que sobre de a
        while (i < a.length) c[k++] = a[i++];
        // Copia lo que sobre de b
        while (j < b.length) c[k++] = b[j++];
        return c;
    }
}
