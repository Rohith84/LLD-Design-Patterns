package strategy;
public class CCPayment implements PaymentStrategy {
    private String name;
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    public void pay(double amount){
        System.out.println("Processing Rs " + amount + " payment with CC of " + this.name);
    }
    public CCPayment(String name, String cardNumber, String cvv, String expiryDate) {
        this.name = name;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }
}
