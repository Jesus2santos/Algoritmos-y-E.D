package ProblemSetUT05;

public class Ej20Main {

    static String arr(int[] v) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            sb.append(v[i]);
            if (i < v.length - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    static void printTabla(String etiqueta, int[] datos, int minVal) {
        System.out.printf("  %-9s", "Valor:");
        for (int i = 0; i < datos.length; i++) System.out.printf(" %2d", minVal + i);
        System.out.println();
        System.out.printf("  %-9s", etiqueta + ":");
        for (int d : datos) System.out.printf(" %2d", d);
        System.out.println();
    }

    public static void main(String[] args) {
        int[] v = {2, 5, 3, 0, 2, 3, 0, 3};

        System.out.println("=== Ejercicio 20 — Cuenta por Distribucion ===");
        System.out.println("Vector: 2 - 5 - 3 - 0 - 2 - 3 - 0 - 3");
        System.out.println();
        System.out.println("Vector inicial: " + arr(v));

        // Encontrar rango
        int max = v[0], min = v[0];
        for (int x : v) { if (x > max) max = x; if (x < min) min = x; }
        int rango = max - min + 1;

        // Tabla de conteo
        int[] count = new int[rango];
        for (int x : v) count[x - min]++;

        System.out.println();
        System.out.println("Paso 1 — Tabla de conteo (cuantas veces aparece cada valor):");
        printTabla("Conteo", count, min);

        // Tabla acumulada
        int[] acum = count.clone();
        for (int i = 1; i < rango; i++) acum[i] += acum[i - 1];

        System.out.println();
        System.out.println("Paso 2 — Tabla acumulada (acum[k] = cantidad de elementos <= k):");
        printTabla("Acum", acum, min);

        // Ubicacion de cada elemento recorriendo de derecha a izquierda
        int[] acumCopy = acum.clone();
        int[] salida = new int[v.length];
        System.out.println();
        System.out.println("Paso 3 — Ubicacion de cada elemento (recorrido derecha a izquierda):");
        System.out.printf("  %-5s  %-5s  %-8s  %s%n", "idx", "v[i]", "posicion", "salida parcial");
        System.out.println("  " + "-".repeat(45));
        for (int i = v.length - 1; i >= 0; i--) {
            int pos = --acumCopy[v[i] - min];
            salida[pos] = v[i];
            System.out.printf("  %-5d  %-5d  %-8d  %s%n", i, v[i], pos, arr(salida));
        }

        System.out.println();
        System.out.println("Vector final ordenado: " + arr(salida));
        System.out.println("Verificacion: " + (TClasificador.estaOrdenado(salida) ? "ORDENADO" : "ERROR"));
    }
}
