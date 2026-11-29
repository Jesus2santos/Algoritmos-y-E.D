package ProblemSetUT05;

public class TClasificador {

    // Insercion Directa
    public static void ordenarPorInsercion(int[] v) {
        for (int i = 1; i < v.length; i++) {
            int clave = v[i];
            int j = i - 1;
            while (j >= 0 && v[j] > clave) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = clave;
        }
    }

    // Shell Sort con secuencia (5, 3, 1)
    public static void shellSort(int[] v) {
        shellSort(v, new int[]{5, 3, 1});
    }

    // Shell Sort con secuencia configurable
    public static void shellSort(int[] v, int[] incrementos) {
        for (int h : incrementos) {
            for (int i = h; i < v.length; i++) {
                int clave = v[i];
                int j = i - h;
                while (j >= 0 && v[j] > clave) {
                    v[j + h] = v[j];
                    j -= h;
                }
                v[j + h] = clave;
            }
        }
    }

    // Burbuja optimizada
    public static void burbuja(int[] v) {
        boolean intercambio;
        for (int i = 0; i < v.length - 1; i++) {
            intercambio = false;
            for (int j = 0; j < v.length - 1 - i; j++) {
                if (v[j] > v[j + 1]) {
                    int tmp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = tmp;
                    intercambio = true;
                }
            }
            if (!intercambio) break;
        }
    }

    // Seleccion Directa
    public static void seleccionDirecta(int[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[minIdx]) minIdx = j;
            }
            if (minIdx != i) {
                int tmp = v[i]; v[i] = v[minIdx]; v[minIdx] = tmp;
            }
        }
    }

    // Quicksort — pivote = mayor de los dos primeros elementos distintos en [izq..der]
    public static void quicksort(int[] v) {
        quicksort(v, 0, v.length - 1);
    }

    private static void quicksort(int[] v, int izq, int der) {
        if (izq >= der) return;
        int pivote = obtenerPivote(v, izq, der);
        if (pivote == -1) return;
        int k = particionar(v, izq, der, pivote);
        quicksort(v, izq, k - 1);
        quicksort(v, k, der);
    }

    private static int obtenerPivote(int[] v, int izq, int der) {
        int primero = v[izq];
        for (int k = izq + 1; k <= der; k++) {
            if (v[k] != primero) return Math.max(primero, v[k]);
        }
        return -1;
    }

    private static int particionar(int[] v, int izq, int der, int pivote) {
        int i = izq, j = der;
        while (i <= j) {
            while (v[i] < pivote) i++;
            while (v[j] >= pivote) j--;
            if (i <= j) {
                int tmp = v[i]; v[i] = v[j]; v[j] = tmp;
                i++; j--;
            }
        }
        return i;
    }

    // Heapsort
    public static void heapsort(int[] v) {
        int n = v.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapifyDown(v, n, i);
        for (int i = n - 1; i > 0; i--) {
            int tmp = v[0]; v[0] = v[i]; v[i] = tmp;
            heapifyDown(v, i, 0);
        }
    }

    static void heapifyDown(int[] v, int n, int i) {
        int mayor = i;
        int izq = 2 * i + 1, der = 2 * i + 2;
        if (izq < n && v[izq] > v[mayor]) mayor = izq;
        if (der < n && v[der] > v[mayor]) mayor = der;
        if (mayor != i) {
            int tmp = v[i]; v[i] = v[mayor]; v[mayor] = tmp;
            heapifyDown(v, n, mayor);
        }
    }

    // Cuenta por Distribucion
    public static void cuentaDistribucion(int[] v) {
        int max = v[0], min = v[0];
        for (int x : v) { if (x > max) max = x; if (x < min) min = x; }
        int rango = max - min + 1;
        int[] acum = new int[rango];
        for (int x : v) acum[x - min]++;
        for (int i = 1; i < rango; i++) acum[i] += acum[i - 1];
        int[] salida = new int[v.length];
        for (int i = v.length - 1; i >= 0; i--) salida[--acum[v[i] - min]] = v[i];
        System.arraycopy(salida, 0, v, 0, v.length);
    }

    public static void clasificar(int[] v, String metodo) {
        switch (metodo.toLowerCase()) {
            case "insercion"    -> ordenarPorInsercion(v);
            case "shell"        -> shellSort(v);
            case "burbuja"      -> burbuja(v);
            case "seleccion"    -> seleccionDirecta(v);
            case "quicksort"    -> quicksort(v);
            case "heapsort"     -> heapsort(v);
            case "distribucion" -> cuentaDistribucion(v);
            default -> throw new IllegalArgumentException("Metodo desconocido: " + metodo);
        }
    }

    public static boolean estaOrdenado(int[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            if (v[i] > v[i + 1]) return false;
        }
        return true;
    }
}
