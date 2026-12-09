import java.util.Scanner;
public class ladder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark");
        int mark =sc.nextInt();
        if(mark>=90 && mark<=100){
            System.out.println("Grade A");
        
        }
        else if (mark>=80){
            System.out.println("Grade B");
        }
        else if(mark>=70){
            System.out.println("Grade C");
        }
        else if(mark>=40){
            System.out.println("Grade D");

        }
        else if(mark<40){
            System.out.println("fail");
        }
        else{
            System.out.println("Invalid mark");
        }
        sc.close();
    }
}
