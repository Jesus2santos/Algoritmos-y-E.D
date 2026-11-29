package ProblemSetUT05;

public class Ej09Main {

    static String arr(int[] v) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            sb.append(String.format("%3d", v[i]));
            if (i < v.length - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        int[] v = {256, 458, 365, 298, 43, 648, 778, 621, 655, 19, 124, 847};
        int[] incrementos = {4, 2, 1};

        System.out.println("=== Ejercicio 9 — Shell Sort con incrementos (4, 2, 1) ===");
        System.out.println("Vector: 256 - 458 - 365 - 298 - 043 - 648 - 778 - 621 - 655 - 019 - 124 - 847");
        System.out.println();
        System.out.println("Inicial: " + arr(v));

        for (int h : incrementos) {
            System.out.println();
            System.out.println("--- Paso con h = " + h + " ---");
            for (int i = h; i < v.length; i++) {
                int clave = v[i];
                int j = i - h;
                boolean movio = false;
                while (j >= 0 && v[j] > clave) {
                    v[j + h] = v[j];
                    j -= h;
                    movio = true;
                }
                v[j + h] = clave;
                if (movio) {
                    System.out.printf("  i=%2d clave=%3d -> %s%n", i, clave, arr(v));
                }
            }
            System.out.println("  Despues de h=" + h + ": " + arr(v));
        }

        System.out.println();
        System.out.println("Resultado final: " + arr(v));
        System.out.println("Verificacion: " + (TClasificador.estaOrdenado(v) ? "ORDENADO" : "ERROR"));
    }
}
