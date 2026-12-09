import  java .util.Scanner;
public class nestedif {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);

        System.out.println("Enter your mark:");
        int mark= sc.nextInt();

        if(mark>35){
            System.out.println("pass");

            if(mark>80){
                System.out.println("Distinction");
            
            }else{
                System.out.println("not Distinction");
            }
        }
        sc.close();
    }
}
