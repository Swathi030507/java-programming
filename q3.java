import java.util.Scanner;

class Employee{
    void calculatebonus(double salary){
        double bonus = salary*0.10;
        salary+=bonus;
        System.out.println("Employee salary with bonus: "+ bonus);
    }
}
class Manager extends Employee{
    @Override 
    void calculatebonus(double salary){
        double bonus = salary *0.15;
        salary += bonus;
        System.out.println("Manager salary with bonus: "+ bonus);
    }
}
public class q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double salary =sc.nextDouble();
        Manager m =new Manager();
        m.calculatebonus(salary);
        sc.close();
    }
}