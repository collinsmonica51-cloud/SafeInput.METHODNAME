import java.util.Scanner;

public class BirthDateTime {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int year = getRangedInt(scanner, "Enter your birth year (1950-2015): ", 1950, 2015);
        int month = getRangedInt(scanner, "Enter your birth month (1-12): ", 1, 12);

        int maxDay;
        switch (month) {
            // Months with 31 days
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                maxDay = 31;
                break;
            // February
            case 2:
                maxDay = 29;
                break;
            // Months with 30 days
            default:
                maxDay = 30;
                break;
        }

        int day = getRangedInt(scanner, "Enter your birth day (1-" + maxDay + "): ", 1, maxDay);
        int hour = getRangedInt(scanner, "Enter your birth hour (1-24): ", 1, 24);
        int minute = getRangedInt(scanner, "Enter your birth minute (1-59): ", 1, 59);

        System.out.println();
        System.out.println("You were born on: " + month + "/" + day + "/" + year);
        System.out.println("At: " + hour + ":" + (minute < 10 ? "0" + minute : minute));

        scanner.close();
    }

    // Validates integer input within a range
    public static int getRangedInt(Scanner scanner, String prompt, int low, int high) {
        int input;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                input = scanner.nextInt();
                if (input >= low && input <= high) {
                    return input;
                } else {
                    System.out.println("Error: Enter a number between " + low + " and " + high + ".");
                }
            } else {
                System.out.println("Error: Please enter a valid integer.");
                scanner.next(); // clear invalid input
            }
        }
    }
}

