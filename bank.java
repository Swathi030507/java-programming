
import java.util.Scanner;

public class bank {
     static String name;
     static Long acc;
     static double balance;                                         
    static void main(){
        System.out.println("Enter your name;"+name);
        System.out.println("Enter account number:"+acc); 
        System.out.println("Balance :"+balance);
    } 
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String name =sc.nextLine();
        long acc=sc.nextLong();
        double balance =sc.nextDouble();
    }
}

