import java.util.Arrays;
import java.util.Scanner;
public class findduplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size : ");
        int elements = sc.nextInt();
        System.out.println("Enter a element:");
        int[] arr = new int[elements];
        for(int i = 0; i < elements; i++){
            arr[i] = sc.nextInt();        
        }
        Arrays.sort(arr);
        for(int i = 0; i < elements - 1; i++){
            if(arr[i]==arr[i+1]){
                System.out.println("Duplicate value : " + arr[i]);
            }
        }
        sc.close();
    }
}