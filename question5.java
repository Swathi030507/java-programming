import java.util.Scanner;
public class question5 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a number1:");
        int num1= sc.nextInt();

        System.out.println("Enter a number2:");
        int num2= sc.nextInt();

        System.out.println("Enter a number3:");
        int num3= sc.nextInt();

        if((num1>num2) && (num1>num3) ||(num2>num1)&&(num2>num3)){
            if(num1>num2){
                System.out.println("The largest number is " + (num1));
            }else{
                System.out.println("The largest number is "+ (num2));
            }
        }else{
            System.out.println("The largest number is "+(num3));       
        }   
        sc.close();
    }
}
