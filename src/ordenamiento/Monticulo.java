package ordenamiento;

import java.util.Scanner;
//ordenamiento por monticulo (HeapSort) en orden ascendentes 
public class Monticulo {
	@SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cantidad de datos: ");
        int n = sc.nextInt();
        int[] a = new int[n]; // Arreglo donde se guardan los datos 
        //Captura los datos 
        for (int i = 0; i < n; i++) {
            System.out.print("Dato " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        ordenar(a);
        //Mostrar el arreglo ya ordenado 
        System.out.print("Orden ascendente:");
        for (int x : a) System.out.print(" " + x);
        System.out.println();
    }

    static void ordenar(int[] a) {
        // 1. Construir el montículo máximo, empezando en el ultimo padre
        for (int i = a.length / 2 - 1; i >= 0; i--) hundir(a, i, a.length);
        // 2. Mandar el mayor al final y reacomodar lo que queda
        for (int fin = a.length - 1; fin > 0; fin--) {
            int temp = a[0]; // Intercambiar la raiz (mayor) con el ultimo
            a[0] = a[fin];
            a[fin] = temp;
            hundir(a, 0, fin);// fin es el nuevo tamaño del monticulo 
        }
    }

    // Baja el elemento i hasta que sea mayor o igual que sus hijos
    static void hundir(int[] a, int i, int n) {
        while (2 * i + 1 < n) { // Mientras tenga un hijo izquierdo 
            int hijo = 2 * i + 1;
            //si el hijo derecho existe y es mayor se elige ese 
            if (hijo + 1 < n && a[hijo + 1] > a[hijo]) hijo++;
            if (a[i] >= a[hijo]) return; // ya esta en su lugar 
            int temp = a[i]; // intercambia padre con hijo 
            a[i] = a[hijo];
            a[hijo] = temp;
            i = hijo; // segur revisando mas abajo 
        }
    }
}