# Numerical Methods Project (Java)

A Java-based application that implements nine numerical methods and regression techniques through an interactive command-line interface.

The project is designed to demonstrate the practical implementation of numerical algorithms, allowing users to enter their own functions, datasets, and linear systems and view the calculated results.

## Project Overview

This project includes three main categories:

### Part A: Root-Finding Methods

Four numerical algorithms for finding approximate roots of mathematical functions:

1. **Bisection Method**
2. **False Position Method (Regula Falsi)**
3. **Newton-Raphson Method**
4. **Secant Method**

The application allows users to enter a mathematical function and the required initial values or interval.

### Part B: Least Squares Regression Models

Three regression techniques for fitting mathematical models to input datasets:

5. **Linear Regression**
   - Model: `y = a + bx`

6. **Exponential Regression**
   - Model: `y = a * e^(bx)`

7. **Power Regression**
   - Model: `y = a * x^b`

The program calculates the regression coefficients and displays predicted values, errors, Sum of Squared Errors (SSE), and R-squared where defined.

### Part C: Iterative Methods for Solving Linear Systems

Two iterative algorithms for solving systems of linear equations:

8. **Jacobi Iterative Method**
9. **Gauss-Seidel Iterative Method**

Both methods support user-defined coefficient matrices, initial guesses, tolerances, and maximum iteration counts.

## Features

- Interactive command-line menu.
- User-defined mathematical functions.
- Built-in mathematical expression parser.
- Support for common mathematical operations and functions.
- User-provided regression datasets.
- Prediction for new input values.
- Iteration tables and approximation errors.
- Residual calculation for linear systems.
- Input validation and error handling.
- Convergence checks and maximum iteration limits.

## Technologies Used

- **Programming Language:** Java
- **Java Version:** Java 17 or later
- **IDE:** IntelliJ IDEA, Eclipse, or NetBeans
- **Interface:** Command-Line Interface (CLI)

No external numerical computation libraries are required. The numerical algorithms are implemented manually using Java.

## Project Structure

```text
NumericalMethodsProject/
│
└── Numerical/
    ├── Main.java
    ├── InputHelper.java
    ├── FunctionParser.java
    ├── RootFinding.java
    ├── Regression.java
    └── LinearSystems.java
```

### File Descriptions

| File | Responsibility |
|---|---|
| `Main.java` | Main menu and program navigation |
| `InputHelper.java` | User input and validation |
| `FunctionParser.java` | Parses and evaluates mathematical expressions |
| `RootFinding.java` | Implements the four root-finding methods |
| `Regression.java` | Implements the three regression models |
| `LinearSystems.java` | Implements Jacobi and Gauss-Seidel methods |

## How to Run

### Requirements

- Install JDK 17 or later.
- Install a Java IDE or use the terminal.

### Using an IDE

1. Clone or download the repository.
2. Open the project in your preferred Java IDE.
3. Make sure all six Java files are in the same source folder and package.
4. Run `Main.java`.

### Using the Terminal

Navigate to the `Numerical` directory and compile the project:

```bash
javac *.java
```

Run the application:

```bash
java Main
```

## Mathematical Function Input

The Root-Finding methods support user-defined expressions.

Examples of supported expressions:

| Expression | Meaning |
|---|---|
| `x^2 - 4` | x squared minus 4 |
| `x^3 - 4*x - 9` | Cubic polynomial |
| `sin(x) + x` | Sine function |
| `cos(x) - x` | Cosine function |
| `sqrt(x) - 2` | Square root function |
| `ln(x) - 1` | Natural logarithm |
| `2x + 5` | Implicit multiplication |

### Supported Operators

- Addition: `+`
- Subtraction: `-`
- Multiplication: `*`
- Division: `/`
- Exponentiation: `^`
- Parentheses: `( )`

### Supported Mathematical Functions

- `sin(x)`
- `cos(x)`
- `tan(x)`
- `exp(x)`
- `ln(x)`
- `log(x)`
- `sqrt(x)`
- `abs(x)`

Constants:
- `pi`
- `e`

**Note:** Use `^` for exponentiation, not `**`.

## Example Test Cases

The following examples can be used to test the implemented algorithms.

### Root-Finding

Function:

```text
f(x) = x^2 - 4
```

Expected root:

```text
x = 2
```

For Bisection and False Position, use an interval such as `[0, 3]`.

For Newton-Raphson, use an initial guess such as `x0 = 3`.

For Secant, use initial guesses such as `x0 = 1` and `x1 = 3`.

### Linear Regression

Dataset:

| x | y |
|---|---|
| 1 | 3 |
| 2 | 5 |
| 3 | 7 |

Expected model:

```text
y = 1 + 2x
```

### Exponential Regression

Example model:

```text
y = 2 * e^x
```

Expected coefficients:

```text
a = 2
b = 1
```

### Power Regression

Example model:

```text
y = 3 * x^2
```

Expected coefficients:

```text
a = 3
b = 2
```

### Linear Systems

Example system:

```text
10x + y = 11
x + 10y = 11
```

Expected solution:

```text
x = 1
y = 1
```

Both Jacobi and Gauss-Seidel can be used to solve this system.

## Implementation Notes

- Root-finding methods use iterative calculations to approximate function roots.
- Newton-Raphson supports both user-provided derivatives and numerical differentiation using the central difference approximation.
- Exponential and Power Regression use logarithmic transformations to convert the models into linear regression problems.
- SSE and R-squared are calculated using the original dataset values.
- Jacobi uses the previous iteration values for updates.
- Gauss-Seidel uses newly calculated values immediately within the same iteration.
- The iterative linear-system methods check both the change between iterations and the residual.

## Limitations

- The expression parser supports a defined set of mathematical operators and functions rather than every possible mathematical notation.
- Numerical methods may fail to converge for certain functions or initial values.
- Diagonal dominance is checked as a useful convergence indicator for iterative linear-system methods, but it is not a complete convergence test.
- Numerical results are approximations and depend on the selected tolerance and maximum number of iterations.

## Project Requirements

This project was developed as part of a Numerical Methods course assignment.

The main objectives are:

- Implement the nine required numerical methods.
- Apply numerical algorithms to practical test cases.
- Display calculated results clearly.
- Handle invalid inputs where applicable.
- Understand and explain the mathematical principles behind each algorithm.

## Author

**Student Project – Numerical Methods**

**Language:** Java

**Project Type:** Individual Academic Project
