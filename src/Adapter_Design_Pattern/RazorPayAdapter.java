package Adapter_Design_Pattern;

public class RazorPayAdapter implements PaymentProcessor {
    private String phoneNumber;
    private static final double USD_TO_INR=92.0;

    public RazorPayAdapter(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void pay(double amountInUSD) {
        double amountInINR= amountInUSD*USD_TO_INR;
        System.out.println("RazorPay Payment of: " + amountInINR + " INR from phone number " + this.phoneNumber);
    }
}
