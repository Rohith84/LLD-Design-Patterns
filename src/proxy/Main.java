package proxy;
public class Main {
    public static void main(String[] args) {
        User admin = new User("ADMIN", Role.ADMIN);
        User user = new User("USER", Role.USER);
        User target=new User("TARGET", Role.USER);

        UserService realService = new UserServiceImpl();
        UserService proxy = new UserServiceProxy(realService);
        proxy.getUser(admin,target);
        proxy.deleteUser(admin,target);
        proxy.getUser(user,target);
        proxy.deleteUser(user,target);
    }
}
