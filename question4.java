import java.util.Scanner;
public class question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your Age:");
        int age=sc.nextInt();

        sc.nextLine();

        System.out.println("Enter your citizenship:");
        String citizen =sc.nextLine();

        if(age>18){
            if("!indian".equals(citizen)){
                System.out.println("You are Indian and above 18 ,So You are eligible for vote.");
            }else{
                System.out.println("You are not Indian so You are not eligible.");
            }
        }
        sc.close();
    }
}
