import java.util.Scanner;

public class Lab3Q1IT24103050 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the price of 1kg of rice: ");
        double pricePerKg = scanner.nextDouble();

        System.out.print("Enter the number of kilograms you want to buy: ");
        double kilograms = scanner.nextDouble();

        double totalAmount = pricePerKg * kilograms;

       System.out.println("Total Amount is:" + totalAmount);

        scanner.close();
    }
}