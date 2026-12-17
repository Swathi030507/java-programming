
import java.util.Scanner;

public class college{
    String name;
    static void displaycollege() {
        System.out.println("NGP College");
    }
    void displayname(){
        System.out.println("Student name:"+name);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        college.displaycollege();
        college s1=new college();
        s1.name =sc.nextLine();
        s1.displayname();
        sc.close();
        }
    }

