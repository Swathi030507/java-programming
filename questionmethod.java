import java.util.Scanner;

public class questionmethod {
    String name;
    long roll;
    int mark;
    void main() {
        System.out.println("Name:"+ name);
        System.out.println("Roll number:"+ roll);
        System.out.println("Mark:"+ mark);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        questionmethod s1 = new questionmethod();
        System.out.println("Enter a name:");
        s1.name =sc.nextLine();
        System.out.println("Enter a rollnumber:");
        s1.roll=sc.nextLong();
        System.out.println("Enter a mark:");
        s1.mark =sc.nextInt();
        s1.main();
        sc.close();
    }
}
