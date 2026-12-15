
import java.util.Scanner;

public class Fibonacci {

    // 1. Iterative Approach
    static void fibonacciIterative(int n) {
        int a = 0, b = 1;

        System.out.print("Iterative: ");

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }

    // 2. Recursive Approach
    static int fibonacciRecursive(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacciRecursive(n - 1)
             + fibonacciRecursive(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        // Calling iterative method
        fibonacciIterative(n);

        // Calling recursive method
        System.out.print("Recursive: ");

        for (int i = 0; i < n; i++) {
            System.out.print(fibonacciRecursive(i) + " ");
        }

        sc.close();
    }
}
