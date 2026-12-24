import java.util.Scanner;

abstract class pay{
    String paytype;
    Double amount;
    pay(String paytype,Double amount){
        this.paytype=paytype;
        this.amount =amount;
    }
    abstract void paying();
}
class Upi extends pay{

    public Upi(Double amount) {
        super("UPI PAYMENT",amount);
    }
    @Override 
    void paying(){
        System.out.println("paying  through "+paytype);
        System.out.println("Amount :"+amount);
        System.out.println("UPI Transaction Successfully");
    }
}
class card extends pay{

    public card(Double amount) {
        super("CARD PAYMENT",amount);
    }
    @Override 
    void paying(){
        System.out.println("paying through "+paytype);
        System.out.println("Amount : "+ amount);
        System.out.println("Card Transaction Successfully");
    }
}
class netbanking extends pay{

    public netbanking(Double amount) {
        super("NET BANKING",amount);
    }
    @Override 
    void paying(){
        System.out.println("paying through "+paytype);
        System.out.println("Amount: "+  amount);
        System.out.println("Net banlking Successfully");
    }
}
public class onlinepayment{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a amount: ");
            double amount =sc.nextDouble();
            pay p1 =new Upi(amount);
            pay p2 = new  card( amount);
            pay p3 = new netbanking(amount);
            p1.paying();
            System.out.println();
            p2.paying();
            System.out.println();
            p3.paying();
        }
}









































public class onlinepayment {
    
}
