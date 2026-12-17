
public class Main {

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== NUMERICAL METHODS ==========");
            System.out.println("1) Bisection          2) False Position");
            System.out.println("3) Newton-Raphson     4) Secant");
            System.out.println("5) Linear Regression  6) Exponential Regression");
            System.out.println("7) Power Regression   8) Jacobi");
            System.out.println("9) Gauss-Seidel       0) Exit");

            int choice = InputHelper.readInt("Choose: ", 0, 9);

            try {

                switch (choice) {

                    case 0:
                        System.out.println("Goodbye!");
                        return;

                    case 1:
                        RootFinding.bracketing(false);
                        break;

                    case 2:
                        RootFinding.bracketing(true);
                        break;

                    case 3:
                        RootFinding.newton();
                        break;

                    case 4:
                        RootFinding.secant();
                        break;

                    case 5:
                    case 6:
                    case 7:
                        Regression.regression(choice);
                        break;

                    case 8:
                        LinearSystems.solve(false);
                        break;

                    case 9:
                        LinearSystems.solve(true);
                        break;
                }

            } catch (IllegalArgumentException | ArithmeticException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Unexpected error: " + e.getMessage());

            }
        }
    }
}

