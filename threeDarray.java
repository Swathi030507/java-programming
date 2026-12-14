
import java.util.Scanner;

public class threeDarray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  a row:");
        int row = sc.nextInt();
        System.out.println("Enter a column:");
        int col =sc.nextInt();
        System.out.println("Enter  a block:");
        int block = sc.nextInt();
        int arr[][][]= new int [row][col][block];
        System.out.println("Enter elements:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                for (int k = 0; k < block; k++) {
                    arr[i][j][k]=sc.nextInt();
                }
            }
        }
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                for (int k = 0; k < block; k++) {
                System.out.print(arr[i][j][k]+" "); 
                }
            System.out.println();
            }
            System.out.println("next block:");
        }
        sc.close();
    }
}
