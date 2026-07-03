import java.util.*;

interface Navigator{
    void navigation();
}

class NavigationStrateg{
    Navigator n ;
    public void chooseVehical(Navigator n){
        this.n = n;
    }

    public void run(){
        n.navigation();
    } 
    
}

class Car implements Navigator{
    @Override
    public void navigation(){
        System.out.println("Car is running");
    }
}

class Bike implements Navigator{
    @Override
    public void navigation(){
        System.out.println("Bike is running");
    }
}

class Truck implements Navigator{
   @Override
   public void navigation(){
        System.out.println("Truck is running");
   }
}

class Main{
public static void main(String[] args){
    NavigationStrateg n= new NavigationStrateg();
    n.chooseVehical(new Bike());
    n.run();
    n.chooseVehical(new Car());
    n.run();    
    }
}



























// ek hi cheez ko krne ke differnt ways mai aata hai tk use krte hai esko hm