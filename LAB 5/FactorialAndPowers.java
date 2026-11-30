
//NAME: BULUS JOHN 
// MATRIC NO: CIS/CSC/24/093//

import java.util.Scanner;

public class FactorialAndPowers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative integer n: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Error: n must be a non-negative integer.");
        } else {
            long factorial = 1;
            long powerOfTwo = 1;

            for (int i = 1; i <= n; i++) {
                factorial *= i; // Multiplies 1 * 2 * 3 * ... * n
                powerOfTwo *= 2; // Multiplies by 2, n times
            }

            System.out.println(n + "! = " + factorial);
            System.out.println("2^" + n + " = " + powerOfTwo);
        }

        scanner.close();
    }
}
