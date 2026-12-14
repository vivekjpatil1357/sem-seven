import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int a = 0, b = 1, c;

        System.out.println("Fibonacci Series:");

        for (int i = 0; i < n; i++) {

            System.out.print(a + " ");

            // Calculate next number
            c = a + b;

            // Update values
            a = b;
            b = c;
        }

        sc.close();
    }
}


class FibonacciRecursive {

    // Recursive function
    static 

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        System.out.println("Fibonacci Series:");

        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        sc.close();
    }
}
