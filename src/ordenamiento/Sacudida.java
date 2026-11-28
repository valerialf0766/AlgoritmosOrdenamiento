package ordenamiento;

/**
 * Ordenamiento Sacudida con bandera (orden ascendente).
 */
public class Sacudida {

    /** Ordena el arreglo de menor a mayor. */
    public static void ordenar(int[] datos) {
        int izquierda = 0;
        int derecha = datos.length - 1;
        boolean huboCambio = true; // bandera

        while (huboCambio && izquierda < derecha) {
            huboCambio = false;

            // Ida: de izquierda a derecha, el mayor se va al final
            for (int i = izquierda; i < derecha; i++) {
                if (datos[i] > datos[i + 1]) {
                    int aux = datos[i];
                    datos[i] = datos[i + 1];
                    datos[i + 1] = aux;
                    huboCambio = true;
                }
            }
            derecha--;

            // Vuelta: de derecha a izquierda, el menor se va al inicio
            for (int i = derecha; i > izquierda; i--) {
                if (datos[i - 1] > datos[i]) {
                    int aux = datos[i];
                    datos[i] = datos[i - 1];
                    datos[i - 1] = aux;
                    huboCambio = true;
                }
            }
            izquierda++;
        }
    }
}