package strategy;

public class PaymentProcesser {
    private PaymentStrategy strategy;
    public PaymentProcesser(PaymentStrategy strategy){
        this.strategy = strategy;
    }
    public void setStrategy(PaymentStrategy strategy){
        this.strategy = strategy;
    }
    public void processPayment(double amount) {
        strategy.pay(amount);
    }
}
