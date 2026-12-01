package ordenamiento;

import java.util.Scanner;

/**
 * Ordenamiento por Montículo (Heap Sort) en orden ascendente.
 * Solo usa variables primitivas y arreglos.
 */
public class Monticulo {

    /**
     * Sirve para probar el algoritmo por separado: captura los datos,
     * los ordena y los muestra. Desde el menú principal no se usa;
     * el menú llama directamente a ordenar().
     */
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cantidad de datos: ");
        int n = sc.nextInt();    // n: cantidad de datos a capturar
        int[] a = new int[n];    // a: arreglo donde se guardan los datos
        // Ciclo que captura cada dato
        for (int i = 0; i < n; i++) {
            System.out.print("Dato " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        ordenar(a);
        // Mostrar el arreglo ya ordenado
        System.out.print("Orden ascendente:");
        for (int x : a) System.out.print(" " + x);
        System.out.println();
    }

    /**
     * Ordena el arreglo de menor a mayor con el método del montículo.
     * Primero convierte el arreglo en un montículo máximo (el mayor queda en la posición 0)
     * y después va mandando el mayor al final.
     *
     * @param a arreglo de enteros a ordenar (se modifica directamente)
     */
    static void ordenar(int[] a) {
        // 1. Construir el montículo máximo, empezando en el último padre (a.length / 2 - 1)
        for (int i = a.length / 2 - 1; i >= 0; i--) hundir(a, i, a.length);
        // 2. Mandar el mayor al final y reacomodar lo que queda
        for (int fin = a.length - 1; fin > 0; fin--) {
            int temp = a[0]; // intercambia la raíz (el mayor) con el último del montículo
            a[0] = a[fin];
            a[fin] = temp;
            hundir(a, 0, fin); // fin es el nuevo tamaño del montículo
        }
    }

    /**
     * Baja el elemento de la posición i hasta que sea mayor o igual que sus hijos.
     *
     * @param a arreglo que representa el montículo
     * @param i posición del elemento que se va a hundir
     * @param n tamaño actual del montículo (lo que está después de n ya está ordenado)
     */
    static void hundir(int[] a, int i, int n) {
        while (2 * i + 1 < n) {          // mientras tenga un hijo izquierdo
            int hijo = 2 * i + 1;        // hijo: posición del hijo izquierdo
            // Si el hijo derecho existe y es mayor, se elige ese
            if (hijo + 1 < n && a[hijo + 1] > a[hijo]) hijo++;
            if (a[i] >= a[hijo]) return; // ya está en su lugar
            int temp = a[i];             // intercambia el padre con el hijo mayor
            a[i] = a[hijo];
            a[hijo] = temp;
            i = hijo;                    // sigue revisando más abajo
        }
    }
}
