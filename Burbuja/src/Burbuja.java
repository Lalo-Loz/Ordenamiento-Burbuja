
import java.util.Arrays;

/**
 * Implementación del algoritmo de Ordenamiento por Burbuja (Bubble Sort).
 * Asignatura: AED-1026 Estructura de Datos - Unidad 5
 */
public class Burbuja {

    /**
     * Ordena un arreglo de números enteros de menor a mayor utilizando el método de burbuja.
     *
     * @param arreglo El arreglo de enteros a ordenar.
     */
    public static void ordenarPorBurbuja(int[] arreglo) {
        int n = arreglo.length;
        boolean intercambiado;

        // Ciclo externo: controla el número de pasadas sobre el arreglo
        for (int i = 0; i < n - 1; i++) {
            intercambiado = false;

            // Ciclo interno: compara elementos adyacentes y los intercambia si están en desorden
            // Se resta 'i' porque los últimos 'i' elementos ya están en su posición final
            for (int j = 0; j < n - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    // Intercambio de elementos (swap)
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    intercambiado = true;
                }
            }

            // Optimización: si no hubo intercambios en esta pasada, el arreglo ya está ordenado
            if (!intercambiado) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        // Arreglo de prueba desordenado
        int[] datos = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("=== PRÁCTICA: ORDENAMIENTO POR BURBUJA ===");
        System.out.println("Arreglo original: " + Arrays.toString(datos));

        // Ejecución del algoritmo
        ordenarPorBurbuja(datos);

        // Salida en consola del resultado
        System.out.println("Arreglo ordenado: " + Arrays.toString(datos));
    }
}
