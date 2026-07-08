package Factory_Design_Pattern;

public class SMS implements Notification {
    @Override
    public void sendNotification() {
        System.out.println("Notification sent via SMS");
    }
}
