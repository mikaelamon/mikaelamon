package package1;

import recursionclass.RecursionClass;

public class Package1 {

    public static void run() {
        System.out.println("\nFactorial of 5: " + RecursionClass.factorial(5));

        System.out.print("Fibonacci: ");
        for (int x = 0; x <= 10; x++) {
            System.out.print(RecursionClass.fibonacci(x) + " ");
        }
        System.out.println();
    }
}

 