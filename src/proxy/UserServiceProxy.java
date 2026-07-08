package proxy;

public class UserServiceProxy implements UserService {
    private final UserService realService;

    public UserServiceProxy(UserService realService) {
        this.realService = realService;
    }

    public void getUser(User caller,User target){
        realService.getUser(caller, target);
    }

    public void deleteUser(User caller,User target){
        if(caller.getRole()==Role.ADMIN || caller.getName().equals(target.getName())){
            realService.deleteUser(caller, target);
        }
        else{
            System.out.println(caller.getName() + " is not authorized to delte " + target.getName());
        }
    }
}
