import java.util.Scanner; 
public class question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the purchase amount:");
        int amount = sc.nextInt();
         
        sc.nextLine();

        System.out.println("Enter membership:");
        String member = sc.nextLine();

        if(amount>=5000){
            if("premium".equals(member)){
                double discount = amount*0.20;
                double bill = amount-discount;
                System.out.println("Your  premium discount amount is "+ (discount));
                System.out.println("your final amount is "+ (bill));
            }else{
                double discount = amount*0.10;
                double bill = amount - discount;
                System.out.println("Your  regular discount amount is "+ (discount));
                System.out.println("your final amount is "+ (bill));
            }
        }else{
            if(amount>=2000){
                double discount = amount*0.05;
                double bill = amount-discount;
                System.out.println("Your discount amount is "+ (discount));
                System.out.println("your final amount is "+ (bill));
            }else{
            System.out.println("Your final amount  without discount is " + (amount));
            }
        }
        sc.close();
    }

}
