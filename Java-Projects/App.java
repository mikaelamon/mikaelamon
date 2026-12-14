import java.util.Scanner;
import package1.Package1;
import recursionclass.RecursionClass;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = "====================";

        // call to sayHi
        RecursionClass.sayHi(5);
        System.out.println(line);

        RecursionClass.countBackwards(5);
        System.out.println(line);

        System.out.println(RecursionClass.addBackwards(10));
        System.out.println(line);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        System.out.println(RecursionClass.factorial(number));
        System.out.println(line);

        // call to Package1
        Package1.run();

        sc.close();
    }
}
