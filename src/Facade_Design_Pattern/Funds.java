package Facade_Design_Pattern;

public class Funds {
    public boolean hasSufficientFunds(double amount){
        System.out.println("Sufficient Funds Available");
        return true;
    }
    public void debit (double amount){
        System.out.println("Debit Rs:" + amount);
    }
}
