
import java.util.Scanner;

public class calculatearea {
    static int area(int l,int b) {
        return l*b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a length:");
        int l = sc.nextInt();
        System.out.println("Enter a breath:");
        int b = sc.nextInt();
        System.out.println("Area of Rectangle:"+l*b);
        area(l, b);
        sc.close();
    }
}
