import java.util.Scanner;
public class question6 {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Year :");
        int year = sc.nextInt();

        if (year%4==0){
            System.out.println( year +" is a leap year.");
        }else{
            System.out.println( year +" is  not a leap year.");
        }
        sc.close();
    }
}
