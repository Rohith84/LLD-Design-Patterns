package Builder_Design_Pattern;

public class Main {
    static void main(String[] args) {
        EmailBuilder builder = new EmailBuilder();
        Email email = builder.setTo("abcd@gmail.com")
                .setSubject("Leave application")
                .setBody("I need leave for 2 days")
                .setCc("efgh@gmail.com")
                .setBcc("ijkl@gmail.com")
                .addAttachment("leave.pdf")
                .addAttachment("attachment.jpg")
                .build();

        System.out.println(email);
    }
}
