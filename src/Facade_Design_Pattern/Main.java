package Facade_Design_Pattern;

public class Main {
    public static void main(String[] args) {
        Account account = new Account();
        Funds funds = new Funds();
        Notification notification = new Notification();
        System.out.println("Starting withdrawl Process....");
        if(account.verifyAccount("ABCD1234") && funds.hasSufficientFunds(1000)){
            funds.debit(100);
            notification.sendNotification("Withdrawl of " + 100 + " successfully completed");
        }
        else{
            System.out.println("Withdrwal Failed");
        }
    }
}
