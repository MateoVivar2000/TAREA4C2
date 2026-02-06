package algoritmosBusqueda;

public class Buscador {
    // Complejidad O(n^2) en matriz o O(n) en arreglo
    public static int secuencial(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) return i;
        }
        return -1;
    }

    // Complejidad O(log n) - Requiere ordenamiento
    public static int binaria(int[] arr, int x) {
        int bajo = 0, alto = arr.length - 1;
        while (bajo <= alto) {
            int medio = bajo + (alto - bajo) / 2;
            if (arr[medio] == x) return medio;
            if (arr[medio] < x) bajo = medio + 1;
            else alto = medio - 1;
        }
        return -1;
    }

    // Complejidad O(log(log n)) - Requiere ordenamiento y distribución uniforme
    public static int interpolacion(int[] arr, int x) {
        int bajo = 0, alto = arr.length - 1;
        while (bajo <= alto && x >= arr[bajo] && x <= arr[alto]) {
            if (bajo == alto) return (arr[bajo] == x) ? bajo : -1;
            int pos = bajo + (((alto - bajo) / (arr[alto] - arr[bajo])) * (x - arr[bajo]));
            if (arr[pos] == x) return pos;
            if (arr[pos] < x) bajo = pos + 1;
            else alto = pos - 1;
        }
        return -1;
    }
}