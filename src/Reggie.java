import java.util.Scanner;
import java.util.regex.Pattern;

public class Reggie {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to Reggie's RegEx Validator ===");

        // Get SSN
        String ssn = getRegExString(scanner, "Enter your SSN (###-##-####): ", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN accepted: " + ssn + "\n");

        // Get UC Student M number
        String mNumber = getRegExString(scanner, "Enter your UC M number (M#####): ", "^(M|m)\\d{5}$");
        System.out.println("UC Student M number accepted: " + mNumber + "\n");

        // Get menu choice
        String menuChoice = getRegExString(scanner,
                "Enter menu choice (O/S/V/Q for Open/Save/View/Quit): ", "^[OoSsVvQq]$");
        System.out.println("Menu choice accepted: " + menuChoice.toUpperCase());

        System.out.println("\nThank you for using Reggie’s RegEx Validator!");
        scanner.close();
    }

    // Method that enforces a regex pattern
    public static String getRegExString(Scanner scanner, String prompt, String regExPattern) {
        String input;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            input = scanner.nextLine();
            if (Pattern.matches(regExPattern, input)) {
                return input;
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }
        return ""; // unreachable, but required by compiler
    }
}



