class payment{
    void pay(String mode,double amount){
        System.out.println("paying "+ amount +" via "+ mode);
    }
} 
class Upipayment extends payment{
    @Override 
    void pay(String mode ,double amount){
        System.out.println("Zero-free UPI "+ amount +" mode ");
    }
}
public class payy {
    public static void main(String[] args) {
        payment p= new Upipayment();
        p.pay("Gpay",1200.50);
    }
    
}
