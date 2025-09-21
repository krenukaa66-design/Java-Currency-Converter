import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Fixed conversion rates (example, not real-time)
        double usdToInr = 83.0;
        double eurToInr = 90.0;
        double inrToUsd = 1 / usdToInr;
        double inrToEur = 1 / eurToInr;

        System.out.println("💱 Welcome to Currency Converter");
        System.out.println("1. USD to INR");
        System.out.println("2. EUR to INR");
        System.out.println("3. INR to USD");
        System.out.println("4. INR to EUR");
        System.out.print("Choose an option (1-4): ");
        int choice = scanner.nextInt();

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        double result = 0;

        switch (choice) {
            case 1:
                result = amount * usdToInr;
                System.out.printf("%.2f USD = %.2f INR\n", amount, result);
                break;
            case 2:
                result = amount * eurToInr;
                System.out.printf("%.2f EUR = %.2f INR\n", amount, result);
                break;
            case 3:
                result = amount * inrToUsd;
                System.out.printf("%.2f INR = %.2f USD\n", amount, result);
                break;
            case 4:
                result = amount * inrToEur;
                System.out.printf("%.2f INR = %.2f EUR\n", amount, result);
                break;
            default:
                System.out.println("❌ Invalid choice!");
        }

        scanner.close();
    }
}