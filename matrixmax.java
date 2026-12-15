
import java.util.Scanner;

public class matrixmax {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("Enter row:");{
            int rows = sc.nextInt();
            System.out.println("Enter columns:");
            int cols = sc.nextInt();
            int[][]arr=new int[rows][cols];
            System.out.println("Enter matrix elements:");
            for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                            arr[i][j]=sc.nextInt();
                        }                
            }
            int max=arr[0][0];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if(arr[i][j]>max){
                        max=arr[i][j];
                    }
                }
                
            }
            System.out.println("larger element = "+max);
        }
        sc.close();
    }
}
