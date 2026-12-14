import java.util.Scanner;
public class matrixtranspose2 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a row:");
        int row = sc.nextInt();
        System.out.println("Enter a column:");
        int col = sc.nextInt();
        int matrix[][]=new int[row][col];
        System.out.println("Enter a element:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                matrix[i][j]=sc.nextInt();
            }
        }
        System.out.println("Original Matrix:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(matrix[i][j]+" ");
            }
        System.out.println();
        }
        System.out.println();
        int rows=matrix.length;
        int cols=matrix[0].length;
        int[][]transpose=new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i]=matrix[i][j];
            }
        }
            System.out.println("Transpose Matrix:");
            for (int i = 0; i < cols; i++) {
                for (int j = 0; j < rows; j++) {
                    System.out.print(transpose[i][j]+" ");
                }
            System.out.println();
        }
    }
}

