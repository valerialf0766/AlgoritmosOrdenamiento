package ordenamiento;

/**
 * Ordenamiento Burbuja con bandera (orden ascendente).
 */
public class Burbuja {

    /** Ordena el arreglo de menor a mayor. */
    public static void ordenar(int[] datos) {
        int n = datos.length;
        boolean huboCambio = true; // bandera
        int vuelta = 1;

        // Si en una vuelta no hubo cambios, ya está ordenado y se detiene
        while (huboCambio && vuelta < n) {
            huboCambio = false;

            for (int i = 0; i < n - vuelta; i++) {
                if (datos[i] > datos[i + 1]) {
                    // Intercambio de dos posiciones
                    int aux = datos[i];
                    datos[i] = datos[i + 1];
                    datos[i + 1] = aux;
                    huboCambio = true;
                }
            }
            vuelta++;
        }
    }
}