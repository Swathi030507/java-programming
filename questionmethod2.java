
import java.util.Scanner;

public class questionmethod2 {
    static void evenodd(int x) {
        if(x%2==0){
            System.out.println("It is even");
        }
        else{
            System.out.println("It is odd");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int x=sc.nextInt();
        questionmethod2.evenodd(x);
        sc.close();
    }
}
