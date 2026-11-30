package ordenamiento;

/**
 * Ordenamiento Sacudida con bandera (orden ascendente).
 * Es una burbuja bidireccional: en la ida manda el mayor al final y
 * en la vuelta manda el menor al inicio.
 */
public class Sacudida {

    /**
     * Ordena el arreglo de menor a mayor.
     *
     * @param datos arreglo que se ordena (se modifica directamente)
     */
    public static void ordenar(int[] datos) {
        int izquierda = 0;              // inicio de la zona aún sin ordenar
        int derecha = datos.length - 1; // final de la zona aún sin ordenar
        boolean huboCambio = true;      // bandera: false si un ciclo completo no hizo cambios

        // Ciclo principal: se detiene si no hubo cambios o si la zona sin ordenar se cerró
        while (huboCambio && izquierda < derecha) {
            huboCambio = false; // se baja la bandera al empezar cada ciclo

            // Ida: de izquierda a derecha, el mayor se va al final
            for (int i = izquierda; i < derecha; i++) {
                if (datos[i] > datos[i + 1]) {
                    // Intercambio de dos posiciones usando una variable auxiliar
                    int aux = datos[i];
                    datos[i] = datos[i + 1];
                    datos[i + 1] = aux;
                    huboCambio = true;
                }
            }
            derecha--; // el mayor ya quedó en su lugar, se reduce la zona por la derecha

            // Vuelta: de derecha a izquierda, el menor se va al inicio
            for (int i = derecha; i > izquierda; i--) {
                if (datos[i - 1] > datos[i]) {
                    // Intercambio de dos posiciones usando una variable auxiliar
                    int aux = datos[i];
                    datos[i] = datos[i - 1];
                    datos[i - 1] = aux;
                    huboCambio = true;
                }
            }
            izquierda++; // el menor ya quedó en su lugar, se reduce la zona por la izquierda
        }
    }
}