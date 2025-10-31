package model;

public class PR {
    private final int degree;
    private double[] betas;
    private double meanX1, meanX2, stdX1, stdX2;

    public PR(int degree) {
        if (degree < 1) throw new IllegalArgumentException("degree >= 1");
        this.degree = degree;
    }

    public PR() {
        this.degree = 5;
    }

    // Ajuste polinomial (x1, x2)
    public void fit(DataSet dataSet) {
        DataPoint[] data = dataSet.getData();
        int n = data.length;

        // 1) medias y desviaciones
        double sumX1 = 0, sumX2 = 0;
        for (DataPoint d : data) {
            sumX1 += d.getX1();
            sumX2 += d.getX2();
        }
        meanX1 = sumX1 / n;
        meanX2 = sumX2 / n;

        double s2x1 = 0, s2x2 = 0;
        for (DataPoint d : data) {
            s2x1 += Math.pow(d.getX1() - meanX1, 2);
            s2x2 += Math.pow(d.getX2() - meanX2, 2);
        }
        stdX1 = Math.sqrt(s2x1 / n);
        stdX2 = Math.sqrt(s2x2 / n);
        if (stdX1 == 0) stdX1 = 1;
        if (stdX2 == 0) stdX2 = 1;

        // 2) matriz de diseño con variables estandarizadas
        int features = (degree + 1) * (degree + 2) / 2; // i+j<=degree
        double[][] X = new double[n][features];
        double[][] Y = new double[n][1];

        for (int i = 0; i < n; i++) {
            double zx1 = (data[i].getX1() - meanX1) / stdX1; // ★
            double zx2 = (data[i].getX2() - meanX2) / stdX2; // ★

            int col = 0;
            for (int dTot = 0; dTot <= degree; dTot++) {
                for (int p = 0; p <= dTot; p++) {
                    int q = dTot - p;
                    X[i][col++] = Math.pow(zx1, p) * Math.pow(zx2, q);
                }
            }
            Y[i][0] = data[i].getY();
        }

        // resolver normal ecuations con RIDGE: (X^T X + λI)^-1 X^T y
        double[][] XT = DiscreteMaths.transpose(X);
        double[][] XTX = DiscreteMaths.multiply(XT, X);
        double[][] XTY = DiscreteMaths.multiply(XT, Y);

        // Regularización Ridge (λ pequeño; ajustable)
        double lambda = 1e-2;
        for (int i = 0; i < features; i++) XTX[i][i] += lambda;

        double[][] INV = DiscreteMaths.inverse(XTX); // llamada a Gauss–Jordan
        double[][] B = DiscreteMaths.multiply(INV, XTY);

        betas = new double[features];
        for (int i = 0; i < features; i++) betas[i] = B[i][0];
    }


    // Predicción para un valor de x1
    public double predict(double x1, double x2) {
        double zx1 = (x1 - meanX1) / stdX1; // ★
        double zx2 = (x2 - meanX2) / stdX2; // ★

        double y = 0;
        int col = 0;
        for (int dTot = 0; dTot <= degree; dTot++) {
            for (int p = 0; p <= dTot; p++) {
                int q = dTot - p;
                y += betas[col++] * Math.pow(zx1, p) * Math.pow(zx2, q);
            }
        }
        return y;
    }

    public void printEquation() {
        System.out.println("ŷ(z1,z2) =");
        int col = 0;
        for (int dTot = 0; dTot <= degree; dTot++) {
            System.out.print("  Grado β" + dTot + ": ");
            for (int p = 0; p <= dTot; p++) {
                int q = dTot - p;
                double b = betas[col++];
                System.out.printf("%+.4f", b);
                if (p + q > 0) {
                    System.out.print("·");
                    if (p > 0) System.out.print("z1" + (p > 1 ? "^" + p : ""));
                    if (p > 0 && q > 0) System.out.print("·");
                    if (q > 0) System.out.print("z2" + (q > 1 ? "^" + q : ""));
                }
                System.out.print("  ");
            }
            System.out.println();
        }

    }

    public void printPolynomialRegression() {
        System.out.print("\nPolynomial Regression:\nŷ = ");
        for (int i = 0; i < betas.length; i++) {
            double b = betas[i];
            String sign = (b >= 0) ? " + " : " - ";
            if (i == 0) sign = (b >= 0) ? "" : "-";
            System.out.printf("%s%.4f", sign, Math.abs(b));
            if (i > 0) System.out.print("·z^" + i);
        }
        System.out.println();
    }

    public static void printOutput(double[][] newData) {
        DataSet ds = new DataSet();
        PR model = new PR();
        model.fit(ds);

        model.printEquation();
        model.printPolynomialRegression();

        // Calcular R² sobre los datos originales
        DataPoint[] data = ds.getData();
        double ssRes = 0, ssTot = 0, meanY = 0;
        for (DataPoint d : data) meanY += d.getY();
        meanY /= data.length;

        for (DataPoint d : data) {
            double yPred = model.predict(d.getX1(), d.getX2());
            ssRes += Math.pow(d.getY() - yPred, 2);
            ssTot += Math.pow(d.getY() - meanY, 2);
        }
        double r2 = 1 - (ssRes / ssTot);
        System.out.printf("\nCoeficiente de determinación R² = %.4f%n", r2);

        // 🔮 Simular nuevos puntos
        System.out.println("\nNUEVOS PUNTOS:");
        for (double[] v : newData) {
            double x1 = v[0], x2 = v[1];
            double yPred = model.predict(x1, x2);
            System.out.printf("x1=%.2f, x2=%.2f → yield estimado=%.3f%n", x1, x2, yPred);
        }
    }

}
