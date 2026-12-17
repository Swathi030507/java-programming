import java.util.Scanner;

public class passbyvalue1 {
    static void age(int x){
        x=19;
        System.out.println("My precious age:"+x);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();
        age(a);
        System.out.println(" My current  age is "+a);
        sc.close();
    }
}
