
//NAME: BULUS JOHN 
// MATRIC NO: CIS/CSC/24/093//

import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Stored credentials
        String correctUsername = "Brightjohaske";
        String correctPassword = "password234";

        // Read login attempt
        System.out.print("Enter username: ");
        String inputUsername = scanner.nextLine();

        System.out.print("Enter password: ");
        String inputPassword = scanner.nextLine();

        // Compare strings using .equals()
        if (correctUsername.equals(inputUsername) && correctPassword.equals(inputPassword)) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }

        scanner.close();
    }
}
