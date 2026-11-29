package ProblemSetUT05;

public class Ej13Main {

    static int[] v;
    static int nParticion = 0;

    static String arr() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            sb.append(String.format("%3d", v[i]));
            if (i < v.length - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    static String sub(int izq, int der) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = izq; i <= der; i++) {
            sb.append(String.format("%3d", v[i]));
            if (i < der) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    // Retorna el valor del pivote (mayor de los dos primeros distintos)
    static int pivote(int izq, int der) {
        int primero = v[izq];
        for (int k = izq + 1; k <= der; k++) {
            if (v[k] != primero) return Math.max(primero, v[k]);
        }
        return -1;
    }

    // Particion Hoare: retorna k tal que v[izq..k-1] < pivote y v[k..der] >= pivote
    static int particionar(int izq, int der, int piv) {
        int i = izq, j = der;
        while (i <= j) {
            while (v[i] < piv) i++;
            while (v[j] >= piv) j--;
            if (i <= j) {
                int tmp = v[i]; v[i] = v[j]; v[j] = tmp;
                i++; j--;
            }
        }
        return i;
    }

    static void quicksort(int izq, int der) {
        if (izq >= der) return;
        int piv = pivote(izq, der);
        if (piv == -1) return;

        System.out.printf("%nParticion %d: v[%d..%d] = %s  pivote = %d%n",
                ++nParticion, izq, der, sub(izq, der), piv);

        int k = particionar(izq, der, piv);

        System.out.printf("  k=%d  |  izquierda[%d..%d]  derecha[%d..%d]%n",
                k, izq, k - 1, k, der);
        System.out.println("  Estado: " + arr());

        quicksort(izq, k - 1);
        quicksort(k, der);
    }

    public static void main(String[] args) {
        v = new int[]{223, 784, 376, 285, 15, 440, 666, 7};

        System.out.println("=== Ejercicio 13 — Quicksort ===");
        System.out.println("Vector: 223 - 784 - 376 - 285 - 015 - 440 - 666 - 007");
        System.out.println("Criterio de pivote: mayor de los dos primeros elementos distintos");
        System.out.println();
        System.out.println("Inicial: " + arr());

        quicksort(0, v.length - 1);

        System.out.println();
        System.out.println("Resultado final: " + arr());
        System.out.println("Verificacion: " + (TClasificador.estaOrdenado(v) ? "ORDENADO" : "ERROR"));
    }
}
