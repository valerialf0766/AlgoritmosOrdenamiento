package ordenamiento;

/**
 * Ordenamiento Burbuja con bandera (orden ascendente).
 * Compara cada pareja de vecinos y los intercambia si están al revés;
 * así los números mayores "flotan" hacia el final del arreglo.
 */
public class Burbuja {

    /**
     * Ordena el arreglo de menor a mayor.
     *
     * @param datos arreglo que se ordena (se modifica directamente)
     */
    public static void ordenar(int[] datos) {
        int n = datos.length;      // cantidad de datos del arreglo
        boolean huboCambio = true; // bandera: false si una vuelta no hizo intercambios
        int vuelta = 1;            // número de pasada; los últimos "vuelta" datos ya están ordenados

        // Ciclo principal: si en una vuelta no hubo cambios, ya está ordenado y se detiene
        while (huboCambio && vuelta < n) {
            huboCambio = false; // se baja la bandera al empezar cada vuelta

            // Recorre las parejas de vecinos; se resta "vuelta" porque el final ya quedó acomodado
            for (int i = 0; i < n - vuelta; i++) {
                // Si el de la izquierda es mayor que su vecino, están al revés
                if (datos[i] > datos[i + 1]) {
                    // Intercambio de dos posiciones usando una variable auxiliar
                    int aux = datos[i];
                    datos[i] = datos[i + 1];
                    datos[i + 1] = aux;
                    huboCambio = true; // se levanta la bandera: hubo un cambio
                }
            }
            vuelta++; // pasa a la siguiente vuelta
        }
    }
}