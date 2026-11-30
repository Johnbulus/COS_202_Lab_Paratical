//NAME: BULUS JOHN 
// MATRIC NO: CIS/CSC/24/093//

import java.util.Scanner;

public class NewlineTrapBroken {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.println("Age: " + age + ", Name: " + fullName);
        scanner.close();
    }
}