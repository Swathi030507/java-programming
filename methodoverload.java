
import java.util.Scanner;

public class methodoverload {
    static int sub(int a ,int b) {
        return a-b;        
    }
    static int sub(int a, int b,int c){
        return a-b-c;
    }
    static double sub(double d,double e){
        return d-e;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number 1:");
        int a =sc.nextInt();

        System.out.print("Enter a number 2:");
        int b=sc .nextInt();

        System.out.print("Enter a number 3:");
        int c =sc.nextInt();
        System.out.println(sub(a, b));
        System.out.println(sub(a, b, c));
        System.out.println("Enter double values:");
        double d = sc.nextDouble();
        double e =sc.nextDouble();
        System.out.println(sub(d, e));

    }
}
