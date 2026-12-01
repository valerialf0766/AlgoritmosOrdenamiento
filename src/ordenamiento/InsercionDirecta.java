package ordenamiento;

/**
 * Ordenamiento por Inserción Directa (ascendente).
 * Solo usa variables primitivas y arreglos.
 */
public class InsercionDirecta {

    /**
     * Ordena el arreglo de menor a mayor y muestra cada pasada.
     *
     * @param datos arreglo de enteros a ordenar (se modifica directamente)
     */
    public static void ordena(int[] datos) {
        // El elemento de la posición 0 ya cuenta como "ordenado",
        // por eso se empieza en i = 1.
        for (int i = 1; i < datos.length; i++) {
            int aux = datos[i]; // aux: elemento que se va a insertar
            int j = i - 1;      // j: último elemento de la parte ya ordenada

            // Recorre a la derecha los elementos mayores que aux para abrirle lugar
            while (j >= 0 && datos[j] > aux) {
                datos[j + 1] = datos[j];
                j--;
            }
            datos[j + 1] = aux; // inserta aux en su lugar

            Main.mostrar("Pasada " + i + " (insertado " + aux + ")", datos);
        }
    }
}
