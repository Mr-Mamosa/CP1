package org.example;

// Kept all your original imports as requested, even if the HTTP ones aren't actively firing
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import org.json.JSONObject;

public class Mainn {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            // Changed from INR/USD to Fahrenheit/Celsius
            System.out.println("1. Fahrenheit to Celsius \n2. Celsius to Fahrenheit \nChoose conversion type (1 or 2): ");
            int choice = scanner.nextInt();

            String targetUnit;
            String sourceUnit;

            if (choice == 1) {
                targetUnit = "Celsius";
                sourceUnit = "Fahrenheit";
            } else if (choice == 2) {
                targetUnit = "Fahrenheit";
                sourceUnit = "Celsius";
            } else {
                System.out.println("❌ Invalid choice!");
                scanner.close();
                return;
            }

            System.out.print("Enter temperature in " + sourceUnit + ": ");
            double amount = scanner.nextDouble();

            double toAmount;

            // Changed the logic: Replaced the HTTP request with your exact formula
            if (choice == 1) {
                // Formula: C = (°F - 32) × 5/9
                toAmount = (amount - 32) * 5.0 / 9.0;
            } else {
                // Reverse Formula for option 2: F = (°C × 9/5) + 32
                toAmount = (amount * 9.0 / 5.0) + 32;
            }

            System.out.println("Conversion Result");
            System.out.printf("%s %.2f = %s %.2f%n", sourceUnit, amount, targetUnit, toAmount);

        } catch (Exception e){
            e.printStackTrace();
        } finally {
            // Good practice to close the scanner
            if(scanner != null) {
                scanner.close();
            }
        }
    }
}