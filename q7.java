import java.util.Scanner;
public class q7 {
    public static void main(String[] args) {
        int even=0;
        int odd=0;
        Scanner sc =new Scanner (System.in);
        System.out.println("Enter a array size:");
        int n= sc.nextInt();
        System.out.println("Enter a element:");
        int[]arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
            if(arr[i]%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("The even present in array is "+even);
        System.out.println("The Odd present in a array is "+odd);
    }
}
