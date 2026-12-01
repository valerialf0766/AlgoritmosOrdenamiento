package ordenamiento;

/**
 * Ordenamiento por Montículo (Heap Sort), ascendente.
 * El arreglo se interpreta como un árbol binario: los hijos de la
 * posición i están en 2*i+1 (izquierdo) y 2*i+2 (derecho).
 * Fase 1: se construye un montículo máximo (cada padre es mayor que sus hijos).
 * Fase 2: se manda el mayor al final y se repara el montículo.
 * Solo usa variables primitivas y arreglos estáticos.
 */
public class Monticulo {

    /**
     * Ordena el arreglo de menor a mayor y muestra cada pasada.
     *
     * @param datos arreglo de enteros a ordenar (se modifica directamente)
     */
    public static void ordenar(int[] datos) {
        // n: cantidad de elementos del arreglo
        int n = datos.length;

        // FASE 1: construir el montículo máximo.
        // Se empieza en el último padre (n/2 - 1) y se sube hasta la raíz,
        // hundiendo cada elemento hasta que cumpla la regla padre > hijos.
        for (int i = n / 2 - 1; i >= 0; i--) {
            hundir(datos, n, i);
        }
        Main.mostrar("Montículo construido", datos);

        // FASE 2: ordenar.
        // fin: última posición del montículo; todo lo que está después
        // de fin ya quedó ordenado.
        for (int fin = n - 1; fin > 0; fin--) {
            // La raíz (posición 0) es el mayor: se intercambia con la posición fin.
            int aux = datos[0];
            datos[0] = datos[fin];
            datos[fin] = aux;

            // Se repara el montículo, que ahora tiene "fin" elementos.
            hundir(datos, fin, 0);

            Main.mostrar("Máximo " + aux + " a la posición " + fin, datos);
        }
    }

    /**
     * Hunde el elemento de la posición "raiz" intercambiándolo con su hijo
     * mayor, hasta que sea mayor que sus hijos o ya no tenga hijos.
     *
     * @param datos    arreglo que contiene el montículo
     * @param cantidad cantidad de elementos que forman el montículo
     * @param raiz     posición del elemento que se va a hundir
     */
    private static void hundir(int[] datos, int cantidad, int raiz) {
        int i = raiz;              // i: posición actual del elemento que se hunde
        boolean termino = false;   // termino: indica cuándo detener el ciclo

        while (!termino) {
            int izq = 2 * i + 1;   // posición del hijo izquierdo
            int der = 2 * i + 2;   // posición del hijo derecho
            int mayor = i;         // mayor: posición del mayor entre padre e hijos

            // Se compara con el hijo izquierdo (si existe dentro del montículo).
            if (izq < cantidad && datos[izq] > datos[mayor]) {
                mayor = izq;
            }
            // Se compara con el hijo derecho (si existe dentro del montículo).
            if (der < cantidad && datos[der] > datos[mayor]) {
                mayor = der;
            }

            if (mayor == i) {
                // El elemento ya es mayor que sus hijos: el montículo está bien.
                termino = true;
            } else {
                // Se intercambia con el hijo mayor y se sigue hundiendo desde ahí.
                int aux = datos[i];
                datos[i] = datos[mayor];
                datos[mayor] = aux;
                i = mayor;
            }
        }
    }
}