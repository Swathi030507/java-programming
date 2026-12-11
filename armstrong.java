import  java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n =sc.nextInt();
        int org=n;
        int sum=0;
        int count=0;
        int temp=n;
        while(temp>0){
            count++;
            temp=temp/10;
        }
        while(n>0){
            int digit=n%10;
            sum+=(int)Math.pow(digit,count);
            n=n/10;
        }
        if(org==sum){
            System.out.println(org+"is a Armstrong number.");
        }else{
            System.out.println(org+" is a not Armstrong number");
        }
        sc.close();
    }
}
