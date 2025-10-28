import java.util.Scanner;

public class FavNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get favorite integer
        System.out.print("Enter your favorite integer: ");
        int favoriteInt = getInt(scanner);

        // Get favorite double
        System.out.print("Enter your favorite double: ");
        double favoriteDouble = getDouble(scanner);

        // Display results
        System.out.println("Your favorite integer is: " + favoriteInt);
        System.out.println("Your favorite double is: " + favoriteDouble);

        scanner.close();
    }

    // Unconstrained getInt method
    public static int getInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid integer: ");
            }
        }
    }

    // Unconstrained getDouble method
    public static double getDouble(Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid double: ");
            }
        }
    }
}

