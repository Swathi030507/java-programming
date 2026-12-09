import java.util.Scanner;
public class question1 {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        
        System.out.println("Enter a number:");
        int number=sc.nextInt();
        
        if(number>0){
            System.out.println("It is positive number.");
        }else{
            System.out.print("It is negative number.");
        }
        sc.close();
    }
}
