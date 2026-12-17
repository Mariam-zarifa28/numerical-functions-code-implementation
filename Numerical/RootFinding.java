import java.util.function.DoubleUnaryOperator;

public class RootFinding {

    // ================= Bisection and False Position =================

    public static void bracketing(boolean falsePosition) {

        DoubleUnaryOperator f = FunctionParser.readFunction("f(x) = ");

        double a = InputHelper.readDouble("Lower bound a: ");
        double b = InputHelper.readDouble("Upper bound b: ");

        if (a >= b) {
            throw new IllegalArgumentException("a must be less than b.");
        }

        double tol = InputHelper.readTolerance();
        int max = InputHelper.readMaxIterations();

        double fa = FunctionParser.eval(f, a);
        double fb = FunctionParser.eval(f, b);

        if (fa == 0) {
            System.out.println("Root = " + a);
            return;
        }

        if (fb == 0) {
            System.out.println("Root = " + b);
            return;
        }

        if (Math.signum(fa) == Math.signum(fb)) {
            throw new IllegalArgumentException(
                    "f(a) and f(b) must have opposite signs.");
        }

        System.out.println(falsePosition
                ? "\nFALSE POSITION METHOD"
                : "\nBISECTION METHOD");

        System.out.printf("%-5s %-14s %-14s %-14s %-14s %-14s%n",
                "i", "a", "b", "c", "f(c)", "error");

        double c = 0;
        double previousC = Double.NaN;
        double startScale = Math.max(Math.abs(fa), Math.abs(fb));

        for (int i = 1; i <= max; i++) {

            double halfWidth = (b - a) / 2.0;

            if (falsePosition) {

                double denominator = fb - fa;

                if (!Double.isFinite(denominator) || denominator == 0) {
                    throw new ArithmeticException(
                            "False Position denominator is zero or invalid.");
                }

                c = a - fa * (b - a) / denominator;

            } else {

                c = a / 2.0 + b / 2.0;
            }

            if (!Double.isFinite(c) || c < a || c > b) {
                throw new ArithmeticException(
                        "Numerical problem. Try a different interval.");
            }

            double fc = FunctionParser.eval(f, c);

            double error = falsePosition ? (b - a) : halfWidth;

            System.out.printf("%-5d %-14.8f %-14.8f %-14.8f %-14.6e %-14.6e%n",
                    i, a, b, c, fc, error);

            if (error <= tol && Math.abs(fc) > startScale) {
                throw new ArithmeticException(
                        "No root found: possible discontinuity near x = " + c);
            }

            // Bisection stops when the interval is small.
            // False Position stops when the estimate stops changing
            // and f(c) is small.
            boolean done = fc == 0
                    || (falsePosition
                    ? Math.abs(c - previousC) <= tol && Math.abs(fc) <= tol
                    : error <= tol);

            if (done) {
                System.out.printf("Root = %.10f%nf(c) = %.6e%nIterations = %d%n",
                        c, fc, i);

                if (Math.abs(fc) > Math.sqrt(tol)) {
                    System.out.println(
                            "Warning: f(c) is not close to zero. Check this root.");
                }
                return;
            }

            previousC = c;

            if (Math.signum(fa) != Math.signum(fc)) {
                b = c;
                fb = fc;
            } else {
                a = c;
                fa = fc;
            }
        }

        System.out.printf(
                "Maximum iterations reached. Last approximation = %.10f%n", c);
    }

    // ================= Newton-Raphson =================

    public static void newton() {

        DoubleUnaryOperator f = FunctionParser.readFunction("f(x) = ");

        DoubleUnaryOperator df;

        // Ask again if the derivative is typed incorrectly
        while (true) {

            String derivative = InputHelper.readLine(
                    "f'(x) = (press Enter for numerical derivative): ");

            if (derivative.isEmpty()) {

                // Central difference with adaptive step size
                df = x -> {
                    double h = Math.cbrt(Math.ulp(1.0))
                            * Math.max(1.0, Math.abs(x));

                    double left = FunctionParser.eval(f, x - h);
                    double right = FunctionParser.eval(f, x + h);

                    return (right - left) / (2.0 * h);
                };
                break;
            }

            try {
                df = FunctionParser.parse(derivative);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid function: " + e.getMessage());
            }
        }

        double x = InputHelper.readDouble("Initial guess x0: ");
        double tol = InputHelper.readTolerance();
        int max = InputHelper.readMaxIterations();

        System.out.println("\nNEWTON-RAPHSON METHOD");

        System.out.printf("%-5s %-16s %-16s %-16s%n",
                "i", "x", "f(x)", "error");

        for (int i = 1; i <= max; i++) {

            double fx = FunctionParser.eval(f, x);

            if (fx == 0) {
                System.out.printf("Root = %.10f%n", x);
                return;
            }

            double d = FunctionParser.eval(df, x);

            if (d == 0) {
                throw new ArithmeticException(
                        "Derivative is zero. Try another initial guess.");
            }

            double next = x - fx / d;

            if (!Double.isFinite(next)) {
                throw new ArithmeticException(
                        "Newton-Raphson produced a non-finite value.");
            }

            double error = Math.abs(next - x);
            double nextFx = FunctionParser.eval(f, next);

            System.out.printf("%-5d %-16.8f %-16.6e %-16.6e%n",
                    i, next, nextFx, error);

            x = next;

            if (nextFx == 0 || (error <= tol && Math.abs(nextFx) <= tol)) {
                System.out.printf("Root = %.10f%nIterations = %d%n", x, i);
                return;
            }
        }

        System.out.printf("Did not converge. Last approximation = %.10f%n", x);
    }

    // ================= Secant Method =================

    public static void secant() {

        DoubleUnaryOperator f = FunctionParser.readFunction("f(x) = ");

        double x0 = InputHelper.readDouble("First guess x0: ");
        double x1 = InputHelper.readDouble("Second guess x1: ");

        if (x0 == x1) {
            throw new IllegalArgumentException("x0 and x1 must be different.");
        }

        double tol = InputHelper.readTolerance();
        int max = InputHelper.readMaxIterations();

        System.out.println("\nSECANT METHOD");

        System.out.printf("%-5s %-16s %-16s %-16s%n",
                "i", "x", "f(x)", "error");

        for (int i = 1; i <= max; i++) {

            double f0 = FunctionParser.eval(f, x0);
            double f1 = FunctionParser.eval(f, x1);

            if (f1 == 0) {
                System.out.printf("Root = %.10f%n", x1);
                return;
            }

            double denominator = f1 - f0;

            if (denominator == 0) {
                throw new ArithmeticException("Secant denominator is zero.");
            }

            double x2 = x1 - f1 * (x1 - x0) / denominator;

            if (!Double.isFinite(x2)) {
                throw new ArithmeticException(
                        "Secant method produced a non-finite value.");
            }

            double error = Math.abs(x2 - x1);
            double f2 = FunctionParser.eval(f, x2);

            System.out.printf("%-5d %-16.8f %-16.6e %-16.6e%n",
                    i, x2, f2, error);

            x0 = x1;
            x1 = x2;

            if (f2 == 0 || (error <= tol && Math.abs(f2) <= tol)) {
                System.out.printf("Root = %.10f%nIterations = %d%n", x2, i);
                return;
            }
        }

        System.out.printf("Did not converge. Last approximation = %.10f%n", x1);
    }
}
