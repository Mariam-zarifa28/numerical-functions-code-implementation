
import java.util.function.DoubleUnaryOperator;

public class FunctionParser {

    public static DoubleUnaryOperator readFunction(String msg) {

        while (true) {

            try {

                String expression = InputHelper.readLine(msg);

                return new Parser(expression).parse();

            } catch (IllegalArgumentException e) {

                System.out.println(
                    "Invalid function: " + e.getMessage()
                );
            }
        }
    }

    public static DoubleUnaryOperator parse(String expression) {

        return new Parser(expression).parse();
    }

    public static double eval(
        DoubleUnaryOperator function,
        double x
    ) {

        double result = function.applyAsDouble(x);

        if (!Double.isFinite(result)) {

            throw new ArithmeticException(
                "Function is undefined or non-finite at x = " + x
            );
        }

        return result;
    }

    static class Parser {

        private final String s;
        private int pos = 0;

        Parser(String text) {

            s = text.toLowerCase().replaceAll("\\s+", "");

            if (s.isEmpty()) {
                throw new IllegalArgumentException("Empty expression.");
            }
        }

        DoubleUnaryOperator parse() {

            DoubleUnaryOperator result = expression();

            if (pos < s.length()) {

                throw new IllegalArgumentException(
                    "Unexpected character: " + s.charAt(pos)
                );
            }

            return result;
        }

        private boolean eat(char c) {

            if (pos < s.length() && s.charAt(pos) == c) {

                pos++;
                return true;
            }

            return false;
        }

        // Addition and subtraction
        private DoubleUnaryOperator expression() {

            DoubleUnaryOperator left = term();

            while (true) {

                DoubleUnaryOperator l = left;

                if (eat('+')) {

                    DoubleUnaryOperator r = term();

                    left = x ->
                        l.applyAsDouble(x) + r.applyAsDouble(x);

                } else if (eat('-')) {

                    DoubleUnaryOperator r = term();

                    left = x ->
                        l.applyAsDouble(x) - r.applyAsDouble(x);

                } else {

                    return left;
                }
            }
        }

        // Multiplication, division and implicit multiplication
        private DoubleUnaryOperator term() {

            DoubleUnaryOperator left = unary();

            while (true) {

                DoubleUnaryOperator l = left;

                if (eat('*')) {

                    DoubleUnaryOperator r = unary();

                    left = x ->
                        l.applyAsDouble(x) * r.applyAsDouble(x);

                } else if (eat('/')) {

                    DoubleUnaryOperator r = unary();

                    left = x ->
                        l.applyAsDouble(x) / r.applyAsDouble(x);

                } else if (startsPrimary()) {

                    DoubleUnaryOperator r = unary();

                    left = x ->
                        l.applyAsDouble(x) * r.applyAsDouble(x);

                } else {

                    return left;
                }
            }
        }

        // Unary signs
        private DoubleUnaryOperator unary() {

            if (eat('-')) {

                DoubleUnaryOperator v = unary();

                return x -> -v.applyAsDouble(x);
            }

            if (eat('+')) {
                return unary();
            }

            return power();
        }

        // Exponentiation
        private DoubleUnaryOperator power() {

            DoubleUnaryOperator base = primary();

            if (eat('^')) {

                DoubleUnaryOperator exponent = unary();

                return x -> Math.pow(
                    base.applyAsDouble(x),
                    exponent.applyAsDouble(x)
                );
            }

            return base;
        }

        private boolean startsPrimary() {

            if (pos >= s.length()) {
                return false;
            }

            char c = s.charAt(pos);

            return Character.isLetter(c)
                || c == '('
                || Character.isDigit(c)
                || c == '.';
        }

        private DoubleUnaryOperator primary() {

            // Parentheses
            if (eat('(')) {

                DoubleUnaryOperator value = expression();

                if (!eat(')')) {
                    throw new IllegalArgumentException(
                        "Missing closing parenthesis."
                    );
                }

                return value;
            }

            // Numbers
            int start = pos;

            boolean hasDigit = false;

            while (pos < s.length()
                && Character.isDigit(s.charAt(pos))) {

                pos++;
                hasDigit = true;
            }

            if (pos < s.length() && s.charAt(pos) == '.') {

                pos++;

                while (pos < s.length()
                    && Character.isDigit(s.charAt(pos))) {

                    pos++;
                    hasDigit = true;
                }
            }

            if (hasDigit) {
                // Scientific notation, such as 1e-3
                if (pos < s.length() && s.charAt(pos) == 'e') {
                    int p = pos + 1;

                    if (p < s.length()
                        && (s.charAt(p) == '+' || s.charAt(p) == '-')) {
                        p++;
                    }

                    if (p < s.length() && Character.isDigit(s.charAt(p))) {
                        while (p < s.length()
                            && Character.isDigit(s.charAt(p))) {
                            p++;
                        }
                        pos = p;
                    }
                }
                double number;

                try {
                    number = Double.parseDouble(
                        s.substring(start, pos)
                    );
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number.");
                }

                return x -> number;
            }

            // Variables, constants and functions
            while (pos < s.length()
                && Character.isLetter(s.charAt(pos))) {

                pos++;
            }

            if (start == pos) {

                throw new IllegalArgumentException(
                    "Unexpected character at position " + pos
                );
            }

            String name = s.substring(start, pos);

            switch (name) {

                case "x":
                    return x -> x;

                case "e":
                    return x -> Math.E;

                case "pi":
                    return x -> Math.PI;
            }

            DoubleUnaryOperator function;

            switch (name) {

                case "sin":
                    function = Math::sin;
                    break;

                case "cos":
                    function = Math::cos;
                    break;

                case "tan":
                    function = Math::tan;
                    break;

                case "exp":
                    function = Math::exp;
                    break;

                case "ln":
                    function = Math::log;
                    break;

                case "log":
                    function = Math::log10;
                    break;

                case "sqrt":
                    function = Math::sqrt;
                    break;

                case "abs":
                    function = Math::abs;
                    break;

                default:
                    throw new IllegalArgumentException(
                        "Unknown function or variable: " + name
                    );
            }

            if (!eat('(')) {

                throw new IllegalArgumentException(
                    "Expected '(' after " + name
                );
            }

            DoubleUnaryOperator argument = expression();

            if (!eat(')')) {

                throw new IllegalArgumentException(
                    "Missing closing parenthesis."
                );
            }

            return x -> function.applyAsDouble(
                argument.applyAsDouble(x)
            );
        }
    }
}

