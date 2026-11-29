package ProblemSetUT05;

public class Ej18Main {

    static String arr(int[] v, int tamHeap) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            if (tamHeap > 0 && i == tamHeap && tamHeap < v.length) sb.append(" | ");
            sb.append(String.format("%2d", v[i]));
            if (i < v.length - 1 && i != tamHeap - 1) sb.append(", ");
        }
        return sb.append("]").toString();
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

    static void printArbol(int[] v, int n) {
        // Imprime el heap como arbol (hasta 15 nodos)
        int niveles = (int) (Math.log(n) / Math.log(2)) + 1;
        int idx = 0;
        for (int nivel = 0; nivel < niveles && idx < n; nivel++) {
            int nodos = (int) Math.pow(2, nivel);
            int espaciado = (int) Math.pow(2, niveles - nivel);
            StringBuilder sb = new StringBuilder();
            sb.append(" ".repeat(espaciado / 2));
            for (int k = 0; k < nodos && idx < n; k++, idx++) {
                sb.append(String.format("%2d", v[idx]));
                if (k < nodos - 1 && idx + 1 < n) sb.append(" ".repeat(espaciado - 2));
            }
            System.out.println("  " + sb);
        }
    }

    public static void main(String[] args) {
        int[] v = {22, 11, 44, 55, 88, 77, 33, 1};
        int n = v.length;

        System.out.println("=== Ejercicio 18 — Heapsort ===");
        System.out.println("Vector: 22 - 11 - 44 - 55 - 88 - 77 - 33 - 01");
        System.out.println();
        System.out.println("Inicial: " + arr(v, n));

        // ---- Fase 1: construccion del max-heap ----
        System.out.println();
        System.out.println("--- FASE 1: Construccion del max-heap ---");
        System.out.println("(heapify desde el ultimo nodo interno hasta la raiz)");
        for (int i = n / 2 - 1; i >= 0; i--) {
            int antes = v[i];
            heapifyDown(v, n, i);
            System.out.printf("  heapify(i=%d, val=%d) -> %s%n", i, antes, arr(v, n));
        }
        System.out.println();
        System.out.println("Max-heap construido: " + arr(v, n));
        System.out.println("Arbol:");
        printArbol(v, n);

        // ---- Fase 2: extracciones ----
        System.out.println();
        System.out.println("--- FASE 2: Extracciones del maximo ---");
        for (int i = n - 1; i > 0; i--) {
            System.out.printf("%nExtraccion %d: raiz=%d  ->  swap con v[%d]=%d%n",
                    n - i, v[0], i, v[i]);
            int tmp = v[0]; v[0] = v[i]; v[i] = tmp;
            heapifyDown(v, i, 0);
            System.out.println("  " + arr(v, i));
        }

        System.out.println();
        System.out.println("Resultado final: " + arr(v, 0));
        System.out.println("Verificacion: " + (TClasificador.estaOrdenado(v) ? "ORDENADO" : "ERROR"));
    }
}
