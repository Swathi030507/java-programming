public class employee {
    String name;
    int amount;
    employee(String n,int a){
        name=n;
        amount=a;
    }
    void display(){
        System.out.println("Enter Employee Name :"+name);
        System.out.println("Employee Salary:"+ amount);
    }
    public static void main(String[] args) {
        employee e1= new employee("ammu", 10000);
        employee e2 =new employee("mathi", 50000);
        e1.display();
        e2.display();
    }
}
