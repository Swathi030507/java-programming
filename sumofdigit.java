
import java.util.Scanner;

public class sumofdigit {
    static void main(int n) {
        int sum=0;
        for (int i = 0; i < n; i++) {
            sum+=n%10;
            n/=10;
        }
        System.out.println("sum of digits:"+sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        main(n);
        sc.close();
    }
}
