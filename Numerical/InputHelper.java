
import java.util.Scanner;

public class InputHelper {

    static final Scanner in = new Scanner(System.in);

    public static String readLine(String msg) {

        System.out.print(msg);

        if (!in.hasNextLine()) {
            System.exit(0);
        }

        return in.nextLine().trim();
    }

    public static double readDouble(String msg) {

        while (true) {

            try {

                double value = Double.parseDouble(readLine(msg));

                if (Double.isFinite(value)) {
                    return value;
                }

            } catch (NumberFormatException ignored) {
            }

            System.out.println("Invalid number. Try again.");
        }
    }

    public static int readInt(String msg, int min, int max) {

        while (true) {

            try {

                int value = Integer.parseInt(readLine(msg));

                if (value >= min && value <= max) {
                    return value;
                }

            } catch (NumberFormatException ignored) {
            }

            System.out.println(
                "Enter an integer from " + min + " to " + max + "."
            );
        }
    }

    public static double readTolerance() {

        while (true) {

            double tolerance = readDouble(
                "Tolerance (e.g. 0.0001): "
            );

            if (tolerance > 0) {
                return tolerance;
            }

            System.out.println("Tolerance must be positive.");
        }
    }

    public static int readMaxIterations() {

        return readInt("Max iterations: ", 1, 10000);
    }
}

