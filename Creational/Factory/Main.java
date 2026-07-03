import java.util.*;

interface PaymentServices{
    void pay();
}

class Upi implements PaymentServices{
    @Override
    public void pay(){
        System.out.println("upi Payment");
    }
}

class Netbanking implements PaymentServices{
    @Override
    public void pay(){
        System.out.println("Net Banking payment");
    } 
}

class Wallet implements PaymentServices{
    @Override
    public void pay(){
        System.out.println("Wallet payment");
    } 
}

// 1. First calling i will use for the single factory (normal factory) this
// solid principle ka Opensess wala rule break kr deta hai so we do not use this type

// 2. work of payment should only payment not to creating the object so it also break
// rule of the single responsibility

// That's why we will not use this instead this we use factory class

// class Payment{
//     public PaymentServices getPayment (String type){
//         if(type.equals("upi")){
//             return new Upi();
//         }
//         else if(type.equals("wallet")){
//             return new Wallet();
//         }
//         else{
//             return new Netbanking();
//         }
//     }
// }


// creating the factory class only have the single responsibility that Create and return the object.

interface PaymentFactory{
    PaymentServices pay();
}

class UPIFactory implements PaymentFactory{
    @Override
    public PaymentServices pay(){
        System.out.println("UPIFactory");
        return new Upi();
    }
}

class WallateFactory implements PaymentFactory{
    @Override
    public  PaymentServices pay(){
        System.out.println("Wallet");
        return new Wallet();
    }
}

class NetBankingFactory implements PaymentFactory{
    @Override
    public  PaymentServices pay(){
        System.out.println("Netbanking");
        return new Netbanking();
        
    }
}


public class Main{
    public static void main(String[] args){
        PaymentFactory factory = new UPIFactory();
        PaymentServices ser= factory.pay();
        ser.pay();
    }
}