package Singleton_Design_Pattern;
public class Main {
    public static void main(String[] args) {
        // new DBConnection("Connection 1");
        // new DBConnection("Connection 2");
        // DBConnection.getConnection("Connection 1");
        // DBConnection.getConnection("Connection 2");
        Thread t1=new Thread(()->{
            DBConnection.getConnection("Connection 1");
        });
        Thread t2=new Thread(()->{
            DBConnection.getConnection("Connection 2");
        });
        t1.start();
        t2.start();
    }
}
