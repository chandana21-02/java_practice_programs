import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Temperature Converter ===");

        while (running) {
            System.out.println("\nChoose conversion:");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Celsius to Kelvin");
            System.out.println("4. Kelvin to Celsius");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Celsius: ");
                    double c1 = scanner.nextDouble();
                    System.out.printf("%.2f °C = %.2f °F%n", c1, (c1 * 9 / 5) + 32);
                    break;

                case 2:
                    System.out.print("Enter Fahrenheit: ");
                    double f1 = scanner.nextDouble();
                    System.out.printf("%.2f °F = %.2f °C%n", f1, (f1 - 32) * 5 / 9);
                    break;

                case 3:
                    System.out.print("Enter Celsius: ");
                    double c2 = scanner.nextDouble();
                    System.out.printf("%.2f °C = %.2f K%n", c2, c2 + 273.15);
                    break;

                case 4:
                    System.out.print("Enter Kelvin: ");
                    double k1 = scanner.nextDouble();
                    System.out.printf("%.2f K = %.2f °C%n", k1, k1 - 273.15);
                    break;

                case 5:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
            }
        }

        scanner.close();
    }
}