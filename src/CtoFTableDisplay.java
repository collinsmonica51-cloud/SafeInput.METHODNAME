public class CtoFTableDisplay {
    public static void main(String[] args) {
        // Table header
        System.out.printf("%-10s %10s\n", "Celsius", "Fahrenheit");
        System.out.println("--------------------------");

        // Loop through Celsius values from -100 to 100
        for (int c = -100; c <= 100; c++) {
            double f = CtoF(c); // call the conversion method
            System.out.printf("%-10d %10.2f\n", c, f);
        }
    }

    /**
     * Converts a Celsius temperature to Fahrenheit.
     *
     * @param celsius the temperature in Celsius
     * @return the temperature in Fahrenheit
     */
    public static double CtoF(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}

