package ordenamiento;

/**
 * Ordenamiento Shell (ascendente).
 * Es una inserción directa que compara elementos separados por un salto;
 * el salto se reduce a la mitad hasta llegar a 1.
 * Solo usa variables primitivas y arreglos.
 */
public class Shell {

    /**
     * Ordena el arreglo de menor a mayor.
     *
     * @param datos arreglo de enteros a ordenar (se modifica directamente)
     */
    public static void ordenar(int[] datos) {
        int n = datos.length;   // n: cantidad de datos
        int salto = n / 2;      // salto: distancia entre los elementos que se comparan

        // Repite mientras el salto sea mayor que 0 (el último salto es 1)
        while (salto > 0) {
            // Inserción directa, pero avanzando de "salto" en "salto"
            for (int i = salto; i < n; i++) {
                int actual = datos[i]; // actual: elemento que se va a acomodar
                int j = i;             // j: posición que se está revisando

                // Mueve hacia la derecha los elementos mayores que "actual"
                while (j >= salto && datos[j - salto] > actual) {
                    datos[j] = datos[j - salto];
                    j = j - salto;
                }
                datos[j] = actual; // coloca el elemento en su lugar
            }
            salto = salto / 2; // el salto se reduce a la mitad en cada ronda
        }
    }
}
