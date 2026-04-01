import java.util.Scanner;

public class Func4 {

    public static int fact(int n) {
        int factorial = 1;

        for(int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }

        return factorial;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number");
        int n = sc.nextInt();

        System.out.println("Factorial of number is: " + fact(n));

        sc.close();
    }
}