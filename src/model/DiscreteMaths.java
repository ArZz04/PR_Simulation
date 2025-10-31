package model;

public class DiscreteMaths {

    // ------------------------------
    // Transponer matriz
    // ------------------------------
    public static double[][] transpose(double[][] m) {
        int r = m.length, c = m[0].length;
        double[][] t = new double[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                t[j][i] = m[i][j];
        return t;
    }

    // ------------------------------
    // Multiplicar matrices
    // ------------------------------
    public static double[][] multiply(double[][] A, double[][] B) {
        int r1 = A.length, c1 = A[0].length, c2 = B[0].length;
        double[][] result = new double[r1][c2];
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c2; j++)
                for (int k = 0; k < c1; k++)
                    result[i][j] += A[i][k] * B[k][j];
        return result;
    }

    // ------------------------------
    // Invertir matriz cuadrada (usando método de Gauss-Jordan)
    // ------------------------------
    public static double[][] inverse(double[][] A) {
        int n = A.length;
        double[][] I = new double[n][n];
        for (int i = 0; i < n; i++) I[i][i] = 1;
        double[][] C = new double[n][2 * n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(A[i], 0, C[i], 0, n);
            System.arraycopy(I[i], 0, C[i], n, n);
        }
        for (int i = 0; i < n; i++) {
            double diag = C[i][i];
            for (int j = 0; j < 2 * n; j++) C[i][j] /= diag;
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = C[k][i];
                    for (int j = 0; j < 2 * n; j++)
                        C[k][j] -= factor * C[i][j];
                }
            }
        }
        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++)
            System.arraycopy(C[i], n, inv[i], 0, n);
        return inv;
    }

}
