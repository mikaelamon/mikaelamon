
package recursionclass;

public class RecursionClass {

    // Recursion method 1
    public static void sayHi(int n) {
        if (n <= 0) {
            System.out.println("Done");
        } else {
            System.out.println("Hello");
            sayHi(n - 1);
        }
    }

    // Recursion method 2: count backwards
    public static int countBackwards(int n) {
        if (n <= 0) {
            return 0;
        } else {
            System.out.println(n);
            return countBackwards(n - 1);
        }
    }

    // Recursion method 3: add backwards
    public static int addBackwards(int n) {
        if (n <= 0) {
            System.out.println("Done");
            return 0;
        } else if (n == 1) {
            System.out.println("Done");
            return 1;
        } else {
            return n + addBackwards(n - 1);
        }
    }

    // Factorial
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Fibonacci
    public static int fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}