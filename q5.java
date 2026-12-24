import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        int sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a array size:");
        int a=sc.nextInt();
        int []arr = new int [a];
        System.out.println("Enter a array elements:");
        for (int i = 0; i < a; i++) {
            arr[i]=sc.nextInt();
            sum=sum+arr[i];
        }
        System.out.println("The Sum is "+sum);
    }
}
