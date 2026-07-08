package Factory_Design_Pattern;

public class NotificationFactory {
    public static Notification getNotification(String type){
        if(type.equalsIgnoreCase("SMS")){
            return new SMS();
        }
        else if(type.equalsIgnoreCase("EMAIL")){
            return new Email();
        }
        throw new IllegalArgumentException("Invalid notification type");
    }
}
