package strategy;

public class UPIPayment implements PaymentStrategy {
    private String id;
    private String pin;

    public void pay(double amount){
        System.out.println("Processing Rs " + amount + " payment from UPI Id of " + this.id + "pin:" + this.pin);
    }
    public UPIPayment(String id, String pin){
        this.id = id;
        this.pin = pin;
    }
}
