package org.example;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import org.json.JSONObject;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("1. INR to USD \n2. USD to INR \nChoose conversion type (1 or 2): ");
            int choice = scanner.nextInt();
            String targetCurrency;
            String sourceCurrency;
            if (choice == 1) {
                targetCurrency = "USD";
                sourceCurrency = "INR";
            } else if (choice == 2) {
                targetCurrency = "INR";
                sourceCurrency = "USD";
            } else {
                System.out.println("❌ Invalid choice!");
                scanner.close();
                return;
            }
            System.out.print("Enter amount in " + sourceCurrency + ": ");
            double amount = scanner.nextDouble();
            String urlString = "http://localhost:3000/convert?to=" + targetCurrency + "&amount=" +
                    amount;
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlString))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());
            JSONObject json = new JSONObject(response.body());
            double fromAmount = json.getDouble("from");
            double toAmount = json.getDouble("to");
            System.out.println("Conversion Result");
            System.out.printf("%s %.2f = %s %.2f%n",sourceCurrency, fromAmount,
                    targetCurrency, toAmount);
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}