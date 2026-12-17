import java.util.Scanner;

public class fruitsclass {
    String fruit;
    static void fruits() {
        System.out.println("I like fruits");
    }
    void displayfruit(){
        System.out.println("My fav fruit:"+fruit);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        fruitsclass.fruits();
        fruitsclass s1=new fruitsclass();
        System.out.println("Enter fruit:");
        s1.fruit =sc.nextLine();
        s1.displayfruit();
        sc.close();
    }
}

