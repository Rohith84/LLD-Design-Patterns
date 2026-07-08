package strategy;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = 0;
        System.out.println("Enter the amount:");
        // if(sc.hasNextDouble()){
        //     amount=sc.nextDouble();
                      
        amount=sc.nextDouble();
        sc.nextLine();
        System.out.println("Select the payment method");
        System.out.println("1. CC");
        System.out.println("2. DC");
        System.out.println("3. UPI");
        System.out.println("Your choice");
        int choice=sc.nextInt();
        sc.nextLine();
        PaymentStrategy strategy=null;
        switch(choice){
            case 1: 
                System.out.println("Enter your name");
                String name=sc.nextLine();
                System.out.println("Enter card number");
                String cardNumber=sc.nextLine();
                System.out.println("Enter CVV");
                String cvv=sc.nextLine();
                System.out.println("Enter expiry date");
                String expiryDate=sc.nextLine();
                strategy=new CCPayment(name, cardNumber, cvv, expiryDate);
                break;
            case 2:
                System.out.println("Enter your name");
                name=sc.nextLine();
                System.out.println("Enter card number");
                cardNumber=sc.nextLine();
                System.out.println("Enter CVV");
                cvv=sc.nextLine();
                System.out.println("Enter expiry date");
                expiryDate=sc.nextLine();
                strategy=new DCPayment(name, cardNumber, cvv, expiryDate);
                break;
            case 3:
                System.out.println("Enter your UPI ID");
                String upiID=sc.nextLine();
                System.out.println("Enter your UPI Pin");
                String upiPin=sc.nextLine();
                strategy=new UPIPayment(upiID, upiPin);
                break;
            default:
                System.out.println("Invalid payment method");
        }
        PaymentProcesser paymentProcesser=new PaymentProcesser(strategy);
        paymentProcesser.processPayment(amount);
        sc.close();
    }
}

