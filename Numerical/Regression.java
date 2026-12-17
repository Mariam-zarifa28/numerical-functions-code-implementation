public class Regression {

    public static void regression(int type) {

        int n = InputHelper.readInt(
                "Number of points: ", 2, 1000
        );

        double[] x = new double[n];
        double[] y = new double[n];

        double[] X = new double[n];
        double[] Y = new double[n];

        // Read dataset
        for (int i = 0; i < n; i++) {

            while (true) {

                x[i] = InputHelper.readDouble(
                        "x[" + (i + 1) + "]: "
                );

                y[i] = InputHelper.readDouble(
                        "y[" + (i + 1) + "]: "
                );

                if (type == 6 && y[i] <= 0) {

                    System.out.println(
                            "Exponential regression requires y > 0."
                    );

                } else if (
                        type == 7 && (x[i] <= 0 || y[i] <= 0)
                ) {

                    System.out.println(
                            "Power regression requires x > 0 and y > 0."
                    );

                } else {

                    break;
                }
            }

            // Transform data
            X[i] = (type == 7) ? Math.log(x[i]) : x[i];

            Y[i] = (type == 5) ? y[i] : Math.log(y[i]);
        }

        // All x values identical means no line can be fitted
        boolean sameX = true;

        double meanX = 0;
        double meanY = 0;

        for (int i = 0; i < n; i++) {

            if (X[i] != X[0]) {
                sameX = false;
            }

            meanX += X[i] / n;
            meanY += Y[i] / n;
        }

        if (sameX) {

            throw new ArithmeticException(
                    "The transformed x values are identical."
            );
        }

        // Summations around the means (less rounding error)
        double sxy = 0;
        double sxx = 0;

        for (int i = 0; i < n; i++) {

            double dx = X[i] - meanX;

            sxy += dx * (Y[i] - meanY);
            sxx += dx * dx;
        }
        if (!Double.isFinite(sxx) || !Double.isFinite(sxy) || sxx == 0) {
            throw new ArithmeticException(
                    "The x or y values are too large or too close to fit a line."
            );
        }
        // Calculate slope and intercept
        double slope = sxy / sxx;

        double intercept = meanY - slope * meanX;

        // Convert parameters
        double a = (type == 5)
                ? intercept
                : Math.exp(intercept);

        double b = slope;
if (type != 5 && (a < Double.MIN_NORMAL || !Double.isFinite(a))) {
    throw new ArithmeticException(
        "Coefficient a is out of range. Use smaller x values.");
}
        if (!Double.isFinite(a) || !Double.isFinite(b)) {

            throw new ArithmeticException(
                    "Invalid regression coefficients."
            );
        }

        // Display model
        System.out.println("\nREGRESSION RESULT");

        if (type == 5) {

            System.out.printf(
                    "Model: y = %.6g + (%.6g)x%n",
                    a, b
            );

        } else if (type == 6) {

            System.out.printf(
                    "Model: y = %.6g * e^(%.6gx)%n",
                    a, b
            );

        } else {

            System.out.printf(
                    "Model: y = %.6g * x^(%.6g)%n",
                    a, b
            );
        }

        // Calculate mean of original y values
        double mean = 0;

        for (double value : y) {
            mean += value;
        }

        mean /= n;

        double sse = 0;
        double sst = 0;

        System.out.printf(
                "%-12s %-12s %-12s %-12s%n",
                "x", "y", "Predicted", "Error"
        );

        // Predictions and errors
        for (int i = 0; i < n; i++) {

            double predicted = predict(type, a, b, x[i]);

            if (!Double.isFinite(predicted)) {

                throw new ArithmeticException(
                        "Prediction is outside the valid numerical range."
                );
            }

            double error = y[i] - predicted;

            sse += error * error;

            sst += Math.pow(y[i] - mean, 2);

            System.out.printf(
                    "%-12.4f %-12.4f %-12.4f %-12.4f%n",
                    x[i], y[i], predicted, error
            );
        }
        if (!Double.isFinite(sse) || !Double.isFinite(sst)) {
            throw new ArithmeticException(
                    "The y values are too large to calculate SSE and R^2."
            );
        }
        // SSE
        System.out.printf(
                "%nSum of Squared Errors (SSE) = %.6f%n",
                sse
        );

        // R squared
        boolean sameY = true;

        for (double value : y) {
            if (value != y[0]) {
                sameY = false;
            }
        }

        if (!sameY && sst > 0) {

            double rSquared = 1 - (sse / sst);

            System.out.printf(
                    "R^2 = %.6f%n",
                    rSquared
            );

        } else {

            System.out.println(
                    "R^2 is undefined because all y values are identical."
            );
        }

        // Prediction
        String answer = InputHelper.readLine(
                "Predict a new value? (y/n): "
        );

        if (answer.equalsIgnoreCase("y")) {

            double value = InputHelper.readDouble("x = ");

            if (type == 7 && value <= 0) {

                throw new IllegalArgumentException(
                        "Power regression requires x > 0."
                );
            }

            double result = predict(type, a, b, value);

            if (!Double.isFinite(result)) {

                throw new ArithmeticException(
                        "Prediction is outside the valid numerical range."
                );
            }

            System.out.printf(
                    "Predicted y = %.6f%n",
                    result
            );
        }
    }

    // Prediction function
    public static double predict(
            int type,
            double a,
            double b,
            double x
    ) {

        if (type == 5) {

            return a + b * x;

        } else if (type == 6) {

            return a * Math.exp(b * x);

        } else {

            return a * Math.pow(x, b);
        }
    }
}
