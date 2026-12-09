
import java.util.Scanner;

public class banking{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number:");
        int num =sc.nextInt();
        double total_amount =785478.54;
        switch(num){
            case 1:
                System.out.println("Deposit");
                double deposit = sc.nextDouble();
                total_amount +=deposit;
                System.out.println("Bank balance:"+total_amount);
                break;
            case 2:
                System.out.println("Withdraw");
                double Withdraw = sc.nextDouble();
                total_amount -=Withdraw;
                System.out.println("Bank balance:"+total_amount);
                break;
            case 3:
                System.out.println("Check balance");
                System.out.println("Bank balance:"+total_amount);
                break;
            case 4:
                System.out.println("Transfer");
                double Transfer = sc.nextDouble();
                total_amount -= Transfer;
                System.out.println("Bank balance:"+total_amount);
                break;
            default:
                System.out.println("Enter valid number");
                break;
        
        }
        sc.close();
    }
}