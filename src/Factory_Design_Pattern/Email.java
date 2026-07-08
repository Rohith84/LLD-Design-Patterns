package Factory_Design_Pattern;

public class Email implements Notification{
    @Override
    public void sendNotification(){
        System.out.println("Notification sent via Email");
    }
}
