import java.util.Scanner;

public class getinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.println("Enter your Name:");
        String name = sc.nextLine();
            
        System.out.println("Enter your Age:");
        int age = sc.nextInt();
            
        System.out.println("Enter your Mark:");
        double mark = sc.nextDouble();
            
        System.out.println(name);
        System.out.println(age);
        System.out.println(mark);
        sc.nextLine();
            
        System.out.println("Enter your fav color:");
        String color =sc.nextLine();
            
        System.out.println("Enter your fav place:");
        String place = sc.nextLine();
            
        System.out.println("Enter your phone number:");
        long number = sc.nextLong();
        System.out.println(color);
        System.out.println(place);
        System.out.println(number);
    }
}



