import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalCost = 0.0;
        boolean moreItems;

        System.out.println("Welcome to the $10 Store!");
        System.out.println("-------------------------");

        do {
            double price = getRangedDouble(scanner,
                    "Enter the price of your item ($0.50 - $10.00): ", 0.50, 10.00);
            totalCost += price;
            moreItems = getYNConfirm(scanner, "Do you have more items? (Y/N): ");
        } while (moreItems);

        System.out.printf("%nYour total is: $%.2f%n", totalCost);
        System.out.println("Thank you for shopping at the $10 Store!");

        scanner.close();
    }

    // Validates a double input within a range
    public static double getRangedDouble(Scanner scanner, String prompt, double low, double high) {
        double input;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                input = scanner.nextDouble();
                if (input >= low && input <= high) {
                    return input;
                } else {
                    System.out.printf("Error: Enter a value between $%.2f and $%.2f.%n", low, high);
                }
            } else {
                System.out.println("Error: Please enter a valid number.");
                scanner.next(); // clear invalid input
            }
        }
    }

    // Yes/No confirmation method
    public static boolean getYNConfirm(Scanner scanner, String prompt) {
        String response;
        while (true) {
            System.out.print(prompt);
            response = scanner.next().trim().toUpperCase();
            if (response.equals("Y")) {
                return true;
            } else if (response.equals("N")) {
                return false;
            } else {
                System.out.println("Error: Please enter Y or N.");
            }
        }
    }
}


