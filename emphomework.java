import java.util.Scanner;
class Employee {
    String name;
    int employeeId;
    int salary;
    Employee(String name, int employeeId, int salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }
}
class Manager extends Employee {
    int bonus;
    Manager(String name, int employeeId, int salary, int bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }
    int calculateTotalSalary() {
        return salary + bonus;
    }
    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}
public class emphomework{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        int employeeId = sc.nextInt();
        int salary = sc.nextInt();
        int bonus = sc.nextInt();

        Manager m = new Manager(name, employeeId, salary, bonus);

        m.display();

        sc.close();
    }
}