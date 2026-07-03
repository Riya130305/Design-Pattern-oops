public class User{
    // object of the stundent 
    private static User s;
    private String name;
    // 
    private User(){
        
    }

    public static User getInstance(){
        if(s==null){
            s=new User();
        }
        else{
            System.out.println("Object is already created");
        }
        return s;
    }
}