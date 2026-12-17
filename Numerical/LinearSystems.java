
public class LinearSystems {

    public static void solve(boolean seidel) {

        int n = InputHelper.readInt(
            "Number of unknowns: ", 2, 20
        );

        double[][] A = new double[n][n];

        double[] B = new double[n];

        // Read coefficient matrix
        for (int i = 0; i < n; i++) {

            System.out.println("Equation " + (i + 1) + ":");

            for (int j = 0; j < n; j++) {

                A[i][j] = InputHelper.readDouble(
                    "a[" + (i + 1) + "][" + (j + 1) + "]: "
                );
            }

            B[i] = InputHelper.readDouble(
                "b[" + (i + 1) + "]: "
            );
        }

        // Check diagonal elements
        for (int i = 0; i < n; i++) {

            if (Math.abs(A[i][i]) < 1e-14) {

                throw new ArithmeticException(
                    "Zero or near-zero diagonal element. Reorder equations."
                );
            }
        }

        // Check diagonal dominance
        boolean diagonallyDominant = true;

        for (int i = 0; i < n; i++) {

            double others = 0;

            for (int j = 0; j < n; j++) {

                if (j != i) {
                    others += Math.abs(A[i][j]);
                }
            }

            if (Math.abs(A[i][i]) <= others) {

                diagonallyDominant = false;
                break;
            }
        }

        if (!diagonallyDominant) {

            System.out.println(
                "Warning: Matrix is not strictly diagonally dominant."
            );

            System.out.println(
                "Convergence is not guaranteed."
            );
        }

        // Initial guesses
        double[] x = new double[n];

        for (int i = 0; i < n; i++) {

            x[i] = InputHelper.readDouble(
                "Initial guess x" + (i + 1) + ": "
            );
        }

        double tol = InputHelper.readTolerance();

        int max = InputHelper.readMaxIterations();

        System.out.println(
            seidel
                ? "\nGAUSS-SEIDEL METHOD"
                : "\nJACOBI METHOD"
        );

        // Iterations
        for (int k = 1; k <= max; k++) {

            double[] old = x.clone();

            double error = 0;

            for (int i = 0; i < n; i++) {

                double sum = B[i];

                for (int j = 0; j < n; j++) {

                    if (j != i) {

                        double value = seidel
                            ? x[j]
                            : old[j];

                        sum -= A[i][j] * value;
                    }
                }

                x[i] = sum / A[i][i];

                if (!Double.isFinite(x[i])) {

                    throw new ArithmeticException(
                        "The method diverged or produced a non-finite value."
                    );
                }

                error = Math.max(
                    error,
                    Math.abs(x[i] - old[i])
                );
            }

            // Calculate residual
            double residual = calculateResidual(A, B, x);

            System.out.print("Iteration " + k + ": ");

            for (int i = 0; i < n; i++) {

                System.out.printf(
                    "x%d = %.8f  ",
                    i + 1, x[i]
                );
            }

            System.out.printf(
                "Error = %.6e  Residual = %.6e%n",
                error, residual
            );

            // Check convergence using both criteria
            if (error <= tol && residual <= tol) {

                System.out.println(
                    "\nConverged after " + k + " iterations."
                );

                System.out.println("Final solution:");

                for (int i = 0; i < n; i++) {

                    System.out.printf(
                        "x%d = %.10f%n",
                        i + 1, x[i]
                    );
                }

                return;
            }
        }

        System.out.println(
            "\nDid not converge within the maximum iterations."
        );
    }

    // Calculate infinity norm of residual
    public static double calculateResidual(
        double[][] A,
        double[] B,
        double[] x
    ) {

        double maxResidual = 0;

        int n = B.length;

        for (int i = 0; i < n; i++) {

            double sum = 0;

            for (int j = 0; j < n; j++) {

                sum += A[i][j] * x[j];
            }

            double residual = Math.abs(B[i] - sum);

            if (!Double.isFinite(residual)) {

                throw new ArithmeticException(
                    "Residual calculation overflowed."
                );
            }

            maxResidual = Math.max(
                maxResidual,
                residual
            );
        }

        return maxResidual;
    }
}

