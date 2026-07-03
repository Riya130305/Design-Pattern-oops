import java.util.*;

public class Main{
    public static void main(String[] args){
        User u1 = User.getInstance();
        User u2 = User.getInstance();

        // Is not allowed as in singleton class we are not allowed to make more then one object
        // User u1 =new User();

        // Reference checking here
        System.out.println(u1==u2);
        
    }

}