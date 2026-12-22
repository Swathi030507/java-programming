class Employee{
    int Emp_id =003;
    String Name ="Chan";
    double salary=25000.00;
    void display(){
        System.out.println(Emp_id);
        System.out.println(Name);
        System.out.println(salary);
    }
}
class  manager extends Employee{

}
class developer extends Employee{

}
public class example {
    public static void main (String[] args) {
        developer d =new developer();
        manager m= new manager();
        d.display();
        m.display();
    }
}
