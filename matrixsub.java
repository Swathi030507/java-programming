
    
import java.util.Scanner;

public class matrixsub {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter a row:");
        int row=sc.nextInt();
        System.out.print("Enter a column:");
        int col= sc.nextInt();
        int A[][]=new int[row][col];
        int B[][]=new int[row][col];
        int C[][]=new int[row][col];
        System.out.println("Enter First matrix:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter Second matrix:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                B[i][j]=sc.nextInt();
            }
        }
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                C[i][j]=A[i][j]-B[i][j];
            }
        }
        System.out.println("Matrix  subtraction");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(C[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}

