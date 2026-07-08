package Adapter_Design_Pattern;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // String selectedMethod="RazorPay";
        PaymentProcessor processor = null;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the method");
        String selectedMethod = sc.nextLine();
        sc.close();
        
        switch (selectedMethod.toLowerCase()) {
            case "stripe":
                processor = new StripeAdapter("0987654321");
                break;
                case "razorpay":
                processor = new RazorPayAdapter("1234567890");
                break;
            default:
                throw new IllegalArgumentException("Invalid Input");
        }
        processor.pay(10);
    }
}
