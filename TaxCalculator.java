import java.util.Scanner;

public class TaxCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for weekly income
        System.out.print("Enter weekly income: ");
        double income = scanner.nextDouble();

        double taxRate;

        // Determine tax rate based on income brackets
        if (income < 500) {
            taxRate = 0.10;
        } else if (income >= 500 && income < 1500) {
            taxRate = 0.15;
        } else if (income >= 1500 && income < 2500) {
            taxRate = 0.20;
        } else {
            taxRate = 0.30;
        }

        // Calculate tax withholding
        double taxWithholding = income * taxRate;

        // Display result
        System.out.printf("Weekly average tax withholding: $%.2f%n", taxWithholding);

        scanner.close();
    }
}
