package Adapter_Design_Pattern;

public class StripeAdapter implements PaymentProcessor {
    private String cardNumber;
    
    public StripeAdapter(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    @Override
    public void pay(double amountInUSD) {
        System.out.println("Stripe Payment of: " + amountInUSD + " USD from card number " + this.cardNumber);
    }
}
