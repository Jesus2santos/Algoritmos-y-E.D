package ProblemSetUT05;

public class Ej15Main {

    static String arr(int[] v) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            sb.append(String.format("%3d", v[i]));
            if (i < v.length - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        int[] v = {223, 784, 376, 285, 15, 440, 666, 7};

        System.out.println("=== Ejercicio 15 — Seleccion Directa ===");
        System.out.println("Vector: 223 - 784 - 376 - 285 - 015 - 440 - 666 - 007");
        System.out.println();
        System.out.println("Inicial: " + arr(v));
        System.out.println();
        System.out.printf("%-3s  %-6s  %-6s  %s%n", "i", "minIdx", "minVal", "Estado tras iteracion");
        System.out.println("-".repeat(68));

        for (int i = 0; i < v.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[minIdx]) minIdx = j;
            }
            String nota = (minIdx == i) ? "  (sin intercambio)" : String.format("  swap(v[%d]=%d, v[%d]=%d)", i, v[i], minIdx, v[minIdx]);
            if (minIdx != i) {
                int tmp = v[i]; v[i] = v[minIdx]; v[minIdx] = tmp;
            }
            System.out.printf("%-3d  %-6d  %-6d  %s%s%n", i, minIdx, v[i], arr(v), nota);
        }

        System.out.println();
        System.out.println("Resultado final: " + arr(v));
        System.out.println("Verificacion: " + (TClasificador.estaOrdenado(v) ? "ORDENADO" : "ERROR"));
    }
}
