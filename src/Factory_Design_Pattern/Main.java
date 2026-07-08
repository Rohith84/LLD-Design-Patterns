package Factory_Design_Pattern;

public class Main {
    public static void main(String[] args) {
        String type="SMS";
        Notification notification;
        if(type.equals("SMS")){
            notification = new SMS();
        }else if(type.equals("EMAIL")){
            notification = new Email();
        }else{
            throw new IllegalArgumentException("Invalid notification type");
        }
        notification.sendNotification();
    }
}
