interface Charger{
     void charge() ;
}
class IphoneCharger{
     void startCharging(){
          System.out.println("Iphone Charging...");
     }
}
class SamsungCharger{
     void beginCharging(){
          System.out.println("Samsung Charging...");
     }
}
class IphoneAdapter implements Charger {
     IphoneCharger i = new IphoneCharger() ;

     public void charge(){
          i.startCharging();
     }   
}

class SamsungAdapter implements Charger {
     SamsungCharger s = new SamsungCharger() ;
     public void charge(){
          s.beginCharging();
     }
}

public class Demo {
     public static void main(String[] args) {
          Charger c = new IphoneAdapter() ;
          c.charge();

          Charger s = new SamsungAdapter() ;
          s.charge();
     }
}