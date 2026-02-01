import java.util.Scanner;

public class FactorialCalculator {

    /**
     * Calculates the factorial of a non-negative number.
     *
     * @param n the number whose factorial is to be calculated
     * @return factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }

        long result = 1L;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative number: ");
        int n = scanner.nextInt();

        long result = factorial(n);
        System.out.println("Factorial of " + n + " is: " + result);

        scanner.close();
    }
}
