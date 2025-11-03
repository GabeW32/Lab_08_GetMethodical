public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.printf("%-10s %10s%n", "Celsius", "Fahrenheit"); // table header
        System.out.println("-------------------------");

        for (int c = -100; c <= 100; c++) {
            double f = CtoF(c); // use the method to convert
            System.out.printf("%-10d %10.2f%n", c, f);
        }
    }

    // Method to convert Celsius to Fahrenheit
    public static double CtoF(double Celsius) {
        return (Celsius * 9 / 5) + 32;
    }
}
