package ProblemSetUT05;

public class Ej05Main {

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

        System.out.println("=== Ejercicio 5 — Insercion Directa ===");
        System.out.println("Vector: 256 - 458 - 365 - 298 - 043 - 648 - 778 - 621 - 655 - 019 - 124 - 847");
        System.out.println();
        System.out.println("Inicial: " + arr(v));
        System.out.println();
        System.out.printf("%-3s  %-5s  %2s  %2s  %s%n", "i", "clave", "C", "M", "Estado");
        System.out.println("-".repeat(72));

        int totalC = 0, totalM = 0;
        for (int i = 1; i < v.length; i++) {
            int clave = v[i];
            int j = i - 1;
            int c = 0, m = 0;
            while (j >= 0) {
                c++;
                if (v[j] > clave) {
                    v[j + 1] = v[j];
                    m++;
                    j--;
                } else {
                    break;
                }
            }
            v[j + 1] = clave;
            totalC += c;
            totalM += m;
            System.out.printf("%-3d  %-5d  %2d  %2d  %s%n", i, clave, c, m, arr(v));
        }

        System.out.println("-".repeat(72));
        System.out.printf("%-3s  %-5s  %2d  %2d%n", "TOT", "", totalC, totalM);
        System.out.println();
        System.out.println("Resultado final: " + arr(v));
        System.out.println("Verificacion: " + (TClasificador.estaOrdenado(v) ? "ORDENADO" : "ERROR"));
    }
}
