import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        int max=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a array size :");
        int n = sc.nextInt();
        int[]arr = new int[n];
        System.out.println("Enter a element:");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
            if (arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("The largest number is "+max);
    }
}
